package com.example.mooddiary.ui.loginandreg.login

/**
 * Состояние экрана авторизации.
 * @param isLoading булева для проверки загрузки экрана
 * @param isSuccess булева для проверки успешности запуска экрана
 * @param errorMessage ошибка, если не откроется экран
 */
data class LoginUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)