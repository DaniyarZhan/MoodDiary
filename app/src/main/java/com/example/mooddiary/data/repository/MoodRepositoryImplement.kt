package com.example.mooddiary.data.repository

import android.util.Log
import com.example.mooddiary.data.local.dao.IMoodEntryDao
import com.example.mooddiary.data.local.entity.MoodEntry
import com.example.mooddiary.data.remote.IRemoteDataSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.time.LocalDate

/**
 * Репозиторий для работы с записями настроения.
 *  Сначала данные сохраняются локально в Room в [localDao], затем (если есть сеть)
 *  отправляются в облако через [IRemoteDataSource].
 */
class MoodRepositoryImplement (
    private val localDao: IMoodEntryDao,
    private val remoteDataSource: IRemoteDataSource
) : IMoodRepository {

    /**
     * Получить записи за период.
     * @param startDate начало периода
     * @param endDate конец периода
     * @return UI обновляться будет автоматически
     */
    override fun getEntriesForPeriod(startDate: LocalDate, endDate: LocalDate): Flow<List<MoodEntry>> {
        return localDao.getEntriesForPeriod(startDate, endDate)
    }

    override suspend fun getEntryById(entryId: Long): MoodEntry? = withContext(Dispatchers.IO) {
        localDao.getEntryById(entryId)
    }

    /**
     * Сохранить запись. Сначала сохраняет локально, потом пытается отправить в облако.
     * withContext позволяет выполнять поток функции в пространстве Dispatchers.IO
     * @param entry хранит запись
     * @return Result.success, если запись сохранена локально, Result.failure при ошибке БД
     */
    override suspend fun saveEntry(entry: MoodEntry): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            //Сохранение локально
            val id = localDao.insertEntry(entry)
            try {
                // Если запись была новой, база сгенерировала ей ID.
                // Обновляем объект, чтобы у записи был ID, созданный облачной БД.
                val entryToSync = if (entry.id == 0L) entry.copy(id = id) else entry

                remoteDataSource.uploadEntry(entryToSync)
                localDao.markAsSynced(listOf(entryToSync.id))
            } catch (e: Exception) {
                Log.d("Network","Нет интернета. Запись сохранена локально и будет отправлена позже.")
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Log.d("DAO", "Проблемы с локальным сохранением")
            Result.failure(e)
        }
    }
    
    /**
     * Синхронизировывает данные с Firebase.
     * withContext позволяет выполнять поток функции в пространстве Dispatchers.IO
     * @param userId идентификатор пользователя
     * @return Нет, так как указан тип Unit, который не возвращает данные
     */
    override suspend fun syncData(userId: String): Unit = withContext(Dispatchers.IO) {
        try {
            //Несинхронизированные записи
            val unsynced = localDao.getUnsyncedEntries()
            if (unsynced.isNotEmpty()) {
                remoteDataSource.uploadEntries(unsynced)
                localDao.markAsSynced(unsynced.map { it.id })
            }

            //Данные с БД (синхронизированные)
            val cloudEntries = remoteDataSource.fetchEntries(userId)
            if (cloudEntries.isNotEmpty()) {
                localDao.insertAll(cloudEntries)
            }
        } catch (e: Exception) {
            Log.d("Network","Синхронизация не удалась: " + e.message)
        }
    }
}