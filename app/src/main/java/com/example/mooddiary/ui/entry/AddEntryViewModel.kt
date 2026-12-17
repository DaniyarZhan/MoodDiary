package com.example.mooddiary.ui.entry

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mooddiary.data.local.entity.MoodEntry
import com.example.mooddiary.data.local.entity.Tag
import com.example.mooddiary.data.repository.FirebaseAuthRepository
import com.example.mooddiary.data.repository.IMoodRepository
import com.example.mooddiary.ui.loginandreg.login.LoginUiState
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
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
            val currentUid = FirebaseAuth.getInstance().currentUser?.uid
            // Создаем объект записи на основе введенных данных
            val entry = MoodEntry(
                userId = currentUid,
                id = currentState.entryId ?: 0L,
                date = currentState.selectedDate,
                moodLevel = currentState.moodLevel,
                note = currentState.note.ifBlank { null }, // Пустую строку сохраняем как null
            )

            // Вызываем репозиторий
            val result = moodRepository.saveEntryWithTags(entry, currentState.selectedTagIds.toList())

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

    val allTags: StateFlow<List<Tag>> = moodRepository.getAllTags()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun toggleTag(tagId: Long) {
        val current = _uiState.value.selectedTagIds
        val newSet = if (tagId in current) current - tagId else current + tagId
        _uiState.value = _uiState.value.copy(selectedTagIds = newSet)
    }

    /**
     * Функция загрузки записи по ID
     * @param entryId ID записи
     */
    fun loadEntry(entryId: Long) {
        viewModelScope.launch {
            // Нужен метод в репозитории: getEntryById
            val entry = moodRepository.getEntryById(entryId)
            entry?.let {
                _uiState.value = _uiState.value.copy(
                    selectedDate = it.date,
                    moodLevel = it.moodLevel,
                    note = it.note ?: "",
                    entryId = it.id
                )
            }
        }
    }

    /**
     * Функция восстановления состояния UI добавления записи
     */
    fun resetUiState() {
        _uiState.value = AddEntryUiState()
    }
}