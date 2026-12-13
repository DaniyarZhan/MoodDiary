package com.example.mooddiary.ui.loginandreg.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mooddiary.data.repository.IAuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel окна регистрации.
 * @param authRepository Репозиторий для работы с аккаунтом.
 */
class RegisterViewModel (
    private val authRepository: IAuthRepository
) : ViewModel() {

    // Приватный поток состояния (можем менять только внутри ViewModel)
    private val _uiState = MutableStateFlow(RegisterUiState())

    //Публичный поток состояния (нельзя менять, но UI может прочитать)
    val uiState = _uiState.asStateFlow()

    /**
     * Функция для регистрации
     * @param email Почта, на основе которой создается аккаунт
     * @param password Пароль аккаунта, чтобы защитить данные от посторонних лиц
     * @param confirmPassword Повторный пароль аккаунта, чтобы подтвердить создание аккаунта с таким паролем
     */
    fun register(email: String, password: String, confirmPassword: String) {
        if (email.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            _uiState.value = RegisterUiState(
                errorMessage = "Не все поля заполнены!"
            )
            return
        }
        if (password.length < 6) {
            _uiState.value = RegisterUiState(
                errorMessage = "Пароль короткий, нужно минимум 6 символов!"
            )
            return
        }
        if (password != confirmPassword) {
            _uiState.value = RegisterUiState(
                errorMessage = "Пароли не совпадают"
            )
            return
        }

        _uiState.value = RegisterUiState(isLoading = true)

        viewModelScope.launch {
            val result = authRepository.register(email,password)
            result.fold(
                onSuccess = {
                    _uiState.value = RegisterUiState(isSuccess = true)
                },
                onFailure = { e ->
                    _uiState.value = RegisterUiState(errorMessage = e.message
                        ?: "Нельзя добавить, произошла ошибка регистрации!")
                }
            )
        }
    }

    /**
     * Обновление состояния экрана
     */
    fun resetUiState() {
        _uiState.value = RegisterUiState()
    }
}