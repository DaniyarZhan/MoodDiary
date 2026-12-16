package com.example.mooddiary.data.repository

import com.example.mooddiary.data.local.entity.MoodEntry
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
}