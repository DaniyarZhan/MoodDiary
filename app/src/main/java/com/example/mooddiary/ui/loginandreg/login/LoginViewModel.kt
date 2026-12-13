package com.example.mooddiary.ui.loginandreg.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mooddiary.data.repository.IAuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel окна авторизации.
 * @param authRepository Репозиторий для работы с аккаунтом.
 */
class LoginViewModel (
    private val authRepository: IAuthRepository
) : ViewModel() {

    // Приватный поток состояния (можем менять только внутри ViewModel)
    private val _uiState = MutableStateFlow(LoginUiState())

    //Публичный поток состояния (нельзя менять, но UI может прочитать)
    val uiState = _uiState.asStateFlow()

    /**
     * Функция для входа
     * @param email Почта, на основе которой заходят в аккаунт
     * @param password Пароль аккаунта, чтобы защитить данные от посторонниих лиц
     */
    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = LoginUiState(errorMessage = "Не все поля заполнены!")
            return
        }
        _uiState.value = LoginUiState(isLoading = true)

        viewModelScope.launch {
            val result = authRepository.login(email,password)
            result.fold(
                onSuccess = {
                    _uiState.value = LoginUiState(isSuccess = true)
                },
                onFailure = { e ->
                    _uiState.value = LoginUiState(errorMessage = e.message
                        ?: "Произошла ошибка входа!")
                }
            )
        }
    }

    /**
     * Обновление состояния экрана
     */
    fun resetUiState() {
        _uiState.value = LoginUiState()
    }
}