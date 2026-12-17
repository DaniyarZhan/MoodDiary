package com.example.mooddiary.data.repository

import com.example.mooddiary.data.local.entity.EntryWithTags
import com.example.mooddiary.data.local.entity.MoodEntry
import com.example.mooddiary.data.local.entity.MoodLevelCount
import com.example.mooddiary.data.local.entity.Tag
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

/**
 * Интерфейс репозитория для работы с записями настроения.
 * UI-слой будет зависеть только от этого интерфейса
 */
interface IMoodRepository {
    /**
     * Получить записи за период.
     * @param startDate начало периода
     * @param endDate конец периода
     * @return UI обновляться будет автоматически
     */
    fun getEntriesForPeriod(startDate: LocalDate, endDate: LocalDate): Flow<List<MoodEntry>>

    /**
     * Получить запись по Id.
     * @param entryId Id записи
     * @return Возвращение записи
     */
    suspend fun getEntryById(entryId: Long): MoodEntry?

    /**
     * Сохранить запись. Сначала сохраняет локально, потом пытается отправить в облако.
     * @param entry хранит запись
     * @return Result<Unit> - чтобы UI мог показать ошибку, если что-то пошло не так или просто завершил операцию
     */
    suspend fun saveEntry(entry: MoodEntry): Result<Unit>

    /**
     * Синхронизировывает данные с Firebase
     * @param userId идентификатор пользователя
     */
    suspend fun syncData(userId: String)

    /**
     * Удалить запись. Сначала сохраняет локально, потом пытается отправить в облако.
     * @param entry хранит запись
     */
    suspend fun deleteEntry(entry: MoodEntry)

    /**
     * Сохраняет запись вместе с выбранными тегами.
     * @param entry Запись
     * @param tagIds Список ID выбранных тегов
     * @return Result<Unit> - чтобы UI мог показать ошибку, если что-то пошло не так или просто завершил операцию
     */
    suspend fun saveEntryWithTags(entry: MoodEntry, tagIds: List<Long>): Result<Unit>

    /**
     * Возвращает все теги.
     * @return Список тегов
     */
    fun getAllTags(): Flow<List<Tag>>

    /**
     * Возвращает средний уровень настроения за день
     * @param startDate Начало периода (день обычно)
     * @param endDate Конец периода (день обычно)
     * @return Средний уровень настроения
     */
    fun getAverageMood(startDate: LocalDate, endDate: LocalDate): Flow<Double?>

    /**
     * Возвращает список записей по уровню настроения
     * @param startDate Начало периода
     * @param endDate Конец периода
     * @return Список записей по уровню настроения
     */
    fun getMoodDistribution(startDate: LocalDate, endDate: LocalDate): Flow<List<MoodLevelCount>>

    /**
     * Возвращает список записей с тегами
     * @param startDate Начало периода
     * @param endDate Конец периода
     * @return Список записей с тегами
     */
    fun getEntriesWithTagsForPeriod(startDate: LocalDate, endDate: LocalDate): Flow<List<EntryWithTags>>
}