package com.example.mooddiary.data.repository

import android.util.Log
import com.example.mooddiary.data.local.dao.IMoodEntryDao
import com.example.mooddiary.data.local.dao.ITagDao
import com.example.mooddiary.data.local.entity.EntryTagReference
import com.example.mooddiary.data.local.entity.EntryWithTags
import com.example.mooddiary.data.local.entity.MoodEntry
import com.example.mooddiary.data.local.entity.MoodLevelCount
import com.example.mooddiary.data.local.entity.Tag
import com.example.mooddiary.data.remote.IRemoteDataSource
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.time.LocalDate

/**
 * Репозиторий для работы с записями настроения.
 *  Сначала данные сохраняются локально в Room в [entryDao] и [tagDao], затем (если есть сеть)
 *  отправляются в облако через [IRemoteDataSource].
 */
class MoodRepositoryImplement (
    private val tagDao: ITagDao,
    private val entryDao: IMoodEntryDao,
    private val remoteDataSource: IRemoteDataSource
) : IMoodRepository {

    private fun getCurrentUserId(): String? = FirebaseAuth.getInstance().currentUser?.uid
    /**
     * Получить записи за период.
     * @param startDate начало периода
     * @param endDate конец периода
     * @return UI обновляться будет автоматически
     */
    override fun getEntriesForPeriod(startDate: LocalDate, endDate: LocalDate): Flow<List<MoodEntry>> {
        val userId = getCurrentUserId() ?: ""
        return entryDao.getEntriesForPeriod(startDate, endDate, userId)
    }

    override suspend fun getEntryById(entryId: Long): MoodEntry? = withContext(Dispatchers.IO) {
        entryDao.getEntryById(entryId)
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
            val id = entryDao.insertEntry(entry)
            try {
                // Если запись была новой, база сгенерировала ей ID.
                // Обновляем объект, чтобы у записи был ID, созданный облачной БД.
                val entryToSync = if (entry.id == 0L) entry.copy(id = id) else entry

                remoteDataSource.uploadEntry(entryToSync)
                entryDao.markAsSynced(listOf(entryToSync.id))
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
            val unsynced = entryDao.getUnsyncedEntries(userId)
            if (unsynced.isNotEmpty()) {
                remoteDataSource.uploadEntries(unsynced)
                entryDao.markAsSynced(unsynced.map { it.id })
            }

            //Данные с БД (синхронизированные)
            val cloudEntries = remoteDataSource.fetchEntries(userId)
            if (cloudEntries.isNotEmpty()) {
                entryDao.insertAll(cloudEntries)
            }
        } catch (e: Exception) {
            Log.d("Network","Синхронизация не удалась: " + e.message)
        }
    }

    /**
     * Удалить запись. Сначала сохраняет локально, потом пытается отправить в облако.
     * @param entry хранит запись
     */
    override suspend fun deleteEntry(entry: MoodEntry) {
        entryDao.deleteEntry(entry)
    }

    /**
     * Сохранить запись с тегами. Сначала сохраняет локально, потом пытается отправить в облако.
     * withContext позволяет выполнять поток функции в пространстве Dispatchers.IO
     * @param entry хранит запись
     * @param tagIds Список тегов записи
     * @return Result.success, если запись сохранена локально, Result.failure при ошибке БД
     */
    override suspend fun saveEntryWithTags(entry: MoodEntry, tagIds: List<Long>): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            // Сохраняем запись
            val entryId = entryDao.insertEntry(entry)
            val actualId = if (entry.id == 0L) entryId else entry.id

            // Удаляем старые связи (если редактируем)
            entryDao.deleteTagLinksForEntry(actualId)

            // Вставляем новые связи
            tagIds.forEach { tagId ->
                entryDao.insertTagLink(EntryTagReference(actualId, tagId))
            }

            // Пытаемся синхронизировать
            try {
                val entryToSync = if (entry.id == 0L) entry.copy(id = actualId) else entry
                remoteDataSource.uploadEntry(entryToSync)
                entryDao.markAsSynced(listOf(actualId))
            } catch (e: Exception) {
                Log.e("ErrorNetwork", "Нет интернета. Запись сохранена локально.")
            }

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Получение всех тегов
     * @return Список тегов
     */
    override fun getAllTags(): Flow<List<Tag>> {
        return tagDao.getAllTags()
    }

    /**
     * Получение среднего уровня настроения
     * @param startDate Начало периода
     * @param endDate Конец периода
     * @return Средний уровень настроения
     */
    override fun getAverageMood(startDate: LocalDate, endDate: LocalDate): Flow<Double?> {
        val userId = getCurrentUserId() ?: ""
        return entryDao.getAverageMood(startDate, endDate, userId)
    }

    /**
     * Получение списка записей по уровням настроения
     * @param startDate Начало периода
     * @param endDate Конец периода
     * @return Список записей по уровням настроения
     */
    override fun getMoodDistribution(startDate: LocalDate, endDate: LocalDate): Flow<List<MoodLevelCount>> {
        val userId = getCurrentUserId() ?: ""
        return entryDao.getMoodDistribution(userId, startDate, endDate)
    }

    /**
     * Получение списка записей с тегами
     * @param startDate Начало периода
     * @param endDate Конец периода
     * @return Список записей с тегами
     */
    override fun getEntriesWithTagsForPeriod(startDate: LocalDate, endDate: LocalDate): Flow<List<EntryWithTags>> {
        val userId = getCurrentUserId() ?: ""
        return entryDao.getEntriesWithTagsForPeriod(userId, startDate, endDate)
    }
}