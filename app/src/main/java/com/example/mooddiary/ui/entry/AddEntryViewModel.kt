package com.example.mooddiary.ui.entry

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mooddiary.data.local.entity.MoodEntry
import com.example.mooddiary.data.repository.IMoodRepository
import com.example.mooddiary.ui.loginandreg.login.LoginUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

/**
 * ViewModel для экрана добавления записи.
 * @param moodRepository Репозиторий для работы с записями.
 */
class AddEntryViewModel (
    private val moodRepository: IMoodRepository
): ViewModel() {

    // Приватный поток состояния (можем менять только внутри ViewModel)
    private val _uiState = MutableStateFlow(AddEntryUiState())

    //Публичный поток состояния (нельзя менять, но UI может прочитать)
    val uiState = _uiState.asStateFlow()

    /**
     * Обновляет выбранную дату
     * @param date Выбранная дата
     */
    fun onDateChanged(date: LocalDate) {
        _uiState.value = _uiState.value.copy(selectedDate = date)
    }

    /**
     * Обновляет уровень настроения.
     * Есть валидация, чтобы нельзя было передать некорректное значение
     * @param level Числовое значение уровня настроения
     */
    fun onMoodLevelChanged(level: Int) {
        if (level in 1..5) {
            _uiState.value = _uiState.value.copy(moodLevel = level)
        }
    }

    /**
     * Обновляет текст заметки.
     * @param text Новый текст заметки
     */
    fun onNoteChanged(text: String) {
        _uiState.value = _uiState.value.copy(note = text)
    }

    /**
     * Сохраняет запись в базу данных через репозиторий.
     * Запускает корутину, чтобы не блокировать UI.
     */
    fun saveEntry() {
        _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)

        //Запуск корутины
        viewModelScope.launch {
            val currentState = _uiState.value

            // Создаем объект записи на основе введенных данных
            val entry = MoodEntry(
                date = currentState.selectedDate,
                moodLevel = currentState.moodLevel,
                note = currentState.note.ifBlank { null }, // Пустую строку сохраняем как null
            )

            // Вызываем репозиторий
            val result = moodRepository.saveEntry(entry)

            // Обрабатываем результат (успех или ошибка)
            result.fold(
                onSuccess = {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        isSaved = true
                    )
                },
                onFailure = { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Ошибка сохранения: ${exception.message}"
                    )
                }
            )
        }
    }

    fun resetUiState() {
        _uiState.value = AddEntryUiState()
    }
}