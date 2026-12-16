package com.example.mooddiary.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.mooddiary.data.local.entity.MoodEntry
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
     * @return Возвращает записи за период
     */
    @Query("SELECT * FROM mood_entries WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getEntriesForPeriod(startDate: LocalDate, endDate: LocalDate): Flow<List<MoodEntry>>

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
     * @param entry Обновляющаяся запись
     */
    @Update
    suspend fun updateEntry(entry: MoodEntry)

    /**
     * @param entry Удаляющаяся запись
     */
    @Delete
    suspend fun deleteEntry(entry: MoodEntry)

    //==========Методы для обработки данных вне FireBase==========

    /**
     * @return Возвращает список записей, не отправленных в удаленную БД
     */
    @Query("SELECT * FROM mood_entries WHERE isSynced = 0")
    suspend fun getUnsyncedEntries(): List<MoodEntry>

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
     * @return Возвращает среднее значение настроения за день (может быть нулевым, если нет записей)
     */
    @Query("SELECT AVG(moodLevel) FROM mood_entries WHERE date BETWEEN :startDate AND :endDate")
    fun getAverageMood(startDate: LocalDate, endDate: LocalDate): Flow<Double?>
}