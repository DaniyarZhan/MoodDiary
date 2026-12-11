package com.example.mooddiary.data.local

import android.content.Context
import androidx.room.Room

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
                .build()

            INSTANCE = instance

            instance //возвращаемое значение
        }
    }
}