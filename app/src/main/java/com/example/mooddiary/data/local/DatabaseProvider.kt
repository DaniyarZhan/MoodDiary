package com.example.mooddiary.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.mooddiary.data.local.entity.Tag
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

/**
 * Нужен для создания единой базы данных с помощью Room,
 * Провайдер базы данных.
 * БД создается единожды за всё время работы приложения.
 */
object DatabaseProvider {

    //Гарантирует, что изменения INSTANCE сразу видны всем потокам.
    @Volatile
    private var INSTANCE: MoodDatabase? = null

    /**
     * Возвращает экземпляр базы данных. Если он еще не создан — создает его.
     * @param context Контекст приложения
     * @return Возвращает базу данных
     */
    fun getDatabase(context: Context): MoodDatabase {
        // Использование единой БД с проверкой через ?:
        // (если null, то выполняется то, что справа)
        return INSTANCE ?: synchronized(this) {
            // Создание БД
            val instance = Room.databaseBuilder(
                context.applicationContext,
                MoodDatabase::class.java,
                "mood_diary_database" // Название файла БД
            )
                .fallbackToDestructiveMigration(false) //удаление только таблиц Room из схемы БД
                .addCallback(object : RoomDatabase.Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        // Заполняем предустановленные теги
                        CoroutineScope(Dispatchers.IO).launch {
                            val tagDao = getDatabase(context).tagDao()
                            tagDao.insertTags(
                                listOf(
                                    Tag(name = "Работа"),
                                    Tag(name = "Спорт"),
                                    Tag(name = "Семья"),
                                    Tag(name = "Отдых"),
                                    Tag(name = "Учёба")
                                )
                            )
                        }
                    }
                })
                .build()

            INSTANCE = instance

            instance //возвращаемое значение
        }
    }


}