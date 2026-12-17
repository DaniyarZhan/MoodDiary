package com.example.mooddiary.ui.entry

import java.time.LocalDate

/**
 * UiState (состояние) для экрана добавления записи
 * @param selectedDate Выбранная дата
 * @param moodLevel Уровень настроения (1-5)
 * @param note Запись, может быть без текста
 * @param selectedTagIds выбранные поля
 * @param isLoading Индикатор загрузки
 * @param isSaved Флаг успешного сохранения
 * @param errorMessage Текст ошибки, может быть пустым
 * @param entryId Идентификатор записи
 */
data class AddEntryUiState(
    val selectedDate: LocalDate = LocalDate.now(),
    val moodLevel: Int = 3, // По умолчанию среднее настроение
    val note: String = "",
    val selectedTagIds: Set<Long> = emptySet(),
    val isLoading: Boolean = false,
    val isSaved: Boolean = false,
    val errorMessage: String? = null,
    val entryId: Long? = null
)
