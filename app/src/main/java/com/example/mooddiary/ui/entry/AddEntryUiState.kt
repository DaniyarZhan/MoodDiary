package com.example.mooddiary.ui.entry

import java.time.LocalDate

/**
 * UiState (состояние) для экрана добавления записиЫ
 */
data class AddEntryUiState(
    val selectedDate: LocalDate = LocalDate.now(), //Выбранная дата
    val moodLevel: Int = 3, // По умолчанию среднее настроение
    val note: String = "", //Запись (может быть без текста)
    val isLoading: Boolean = false, // Индикатор загрузки
    val isSaved: Boolean = false,   // Флаг успешного сохранения
    val errorMessage: String? = null // Текст ошибки
)
