package com.example.mooddiary.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.mooddiary.data.local.entity.EntryTagReference
import com.example.mooddiary.data.local.entity.EntryWithTags
import com.example.mooddiary.data.local.entity.MoodEntry
import com.example.mooddiary.data.local.entity.MoodLevelCount
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

/**
 * DAO (Data Access Object) — интерфейс для взаимодействия с таблицей MoodEntry,
 * Содержит методы для CRUD-операций и аналитических запросов
 */
@Dao
interface IMoodEntryDao {
    /**
     * Возвращает запись за конкретную дату
     * @param date Дата записи
     * @return Возвращает запись или null, если за данный день нет записей
     */
    @Query("SELECT * FROM mood_entries WHERE date = :date LIMIT 1")
    suspend fun getEntryByDate(date: LocalDate): MoodEntry?

    /**
     * Возвращает запись за конкретную дату
     * @param id Идентификатор записи
     * @return Возвращает запись или null, если за данный день нет записей
     */
    @Query("SELECT * FROM mood_entries WHERE id = :id LIMIT 1")
    suspend fun getEntryById(id: Long): MoodEntry?

    /**
     * Возвращает все записи за период,
     * Используется Flow, чтобы UI автоматически обновлялся при изменении данных
     * @param startDate Начало периода записей
     * @param endDate Конец периода записей
     * @param userId Идентификатор пользователя
     * @return Возвращает записи за период
     */
    @Query("SELECT * FROM mood_entries WHERE date BETWEEN :startDate AND :endDate AND userId = :userId ORDER BY date DESC")
    fun getEntriesForPeriod(startDate: LocalDate, endDate: LocalDate, userId: String): Flow<List<MoodEntry>>

    /**
     * Сохраняет новую запись. Если запись с таким ID уже существует — заменяет её
     * @param entry Новая запись
     * @return Возвращает ID вставленной записи в виде Long
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: MoodEntry): Long

    /**
     * Вставка или обновление (если запись пришла из Firebase)
     * @param entries Список записей
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entries: List<MoodEntry>)

    /**
     * Обновляет запись
     * @param entry Обновляющаяся запись
     */
    @Update
    suspend fun updateEntry(entry: MoodEntry)

    /**
     * Удаляет запись
     * @param entry Удаляющаяся запись
     */
    @Delete
    suspend fun deleteEntry(entry: MoodEntry)

    //==========Методы для работы связи с тегами
    /**
     * Удаляет все связи для записи.
     * @param entryId Идентификатор записи
     */
    @Query("DELETE FROM entry_tag_ref WHERE entryId = :entryId")
    suspend fun deleteTagLinksForEntry(entryId: Long)

    /**
     * Вставляет связь записи с тегом.
     * @param ref Связь со связующей таблицей
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTagLink(ref: EntryTagReference)

    /**
     * Возвращает записи с тегами за период.
     * @param startDate Начало периода
     * @param endDate Конец периода
     * @param userId Идентификатор пользователя
     * @return Список записей с тегами
     */
    @Transaction
    @Query("SELECT * FROM mood_entries WHERE userId = :userId AND date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getEntriesWithTagsForPeriod(userId: String, startDate: LocalDate, endDate: LocalDate): Flow<List<EntryWithTags>>

    //==========Методы для обработки данных вне FireBase==========

    /**
     * Возвращает список записей, не отправленных в удаленную БД
     * @param userId Идентификатор пользователя
     * @return Список записей
     */
    @Query("SELECT * FROM mood_entries WHERE isSynced = 0 AND userId = :userId")
    suspend fun getUnsyncedEntries(userId: String): List<MoodEntry>

    /**
     * Помечает записи как синхронизированные
     * @param entryIds Список идентификаторов записей
     */
    @Query("UPDATE mood_entries SET isSynced = 1 WHERE id IN (:entryIds)")
    suspend fun markAsSynced(entryIds: List<Long>)

    //==========Аналитические методы==========

    /**
     * Возвращает среднее настроение за период
     * @param startDate Начало периода
     * @param endDate Конец периода
     * @param userId Идентификатор пользователя
     * @return Среднее значение настроения за день (может быть нулевым, если нет записей)
     */
    @Query("SELECT AVG(moodLevel) FROM mood_entries WHERE date BETWEEN :startDate AND :endDate AND userId = :userId")
    fun getAverageMood(startDate: LocalDate, endDate: LocalDate, userId: String): Flow<Double?>

    /**
     * Возвращает распределение по уровням настроения (сколько записей каждого уровня).
     * @param userId Идентификатор пользователя
     * @param startDate Начало периода
     * @param endDate Конец периода
     * @return Список записей по уровням настроениям
     */
    @Query("SELECT moodLevel, COUNT(*) as count FROM mood_entries WHERE userId = :userId AND date BETWEEN :startDate AND :endDate GROUP BY moodLevel ORDER BY moodLevel")
    fun getMoodDistribution(userId: String, startDate: LocalDate, endDate: LocalDate): Flow<List<MoodLevelCount>>
}