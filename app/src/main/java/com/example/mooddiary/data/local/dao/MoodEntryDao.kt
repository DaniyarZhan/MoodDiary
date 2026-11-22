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
interface MoodEntryDao {
    /**
     * Возвращает запись за конкретную дату
     */
    @Query("SELECT * FROM mood_entries WHERE date = :date LIMIT 1")
    suspend fun getEntryByDate(date: LocalDate): MoodEntry?

    /**
     * Возвращает все записи за период,
     * Используется Flow, чтобы UI автоматически обновлялся при изменении данных
     */
    @Query("SELECT * FROM mood_entries WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getEntriesForPeriod(startDate: LocalDate, endDate: LocalDate): Flow<List<MoodEntry>>

    /**
     * Сохраняет новую запись. Если запись с таким ID уже существует — заменяет её,
     * Возвращает ID вставленной записи в виде Long
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: MoodEntry): Long

    /**
     * Обновляет существующую запись
     */
    @Update
    suspend fun updateEntry(entry: MoodEntry)

    /**
     * Удаляет запись
     */
    @Delete
    suspend fun deleteEntry(entry: MoodEntry)

    //Методы для обработки данных вне FireBase

    /**
     * Возвращает список записей, которые еще не были отправлены в Firebase
     */
    @Query("SELECT * FROM mood_entries WHERE isSynced = 0")
    suspend fun getUnsyncedEntries(): List<MoodEntry>

    /**
     * Помечает записи как синхронизированные
     */
    @Query("UPDATE mood_entries SET isSynced = 1 WHERE id IN (:entryIds)")
    suspend fun markAsSynced(entryIds: List<Long>)

    // Аналитические методы

    /**
     * Возвращает среднее настроение за период
     */
    @Query("SELECT AVG(moodLevel) FROM mood_entries WHERE date BETWEEN :startDate AND :endDate")
    fun getAverageMood(startDate: LocalDate, endDate: LocalDate): Flow<Double?>


}