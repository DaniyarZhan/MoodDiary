package com.example.mooddiary.ui.authandreg.auth

/**
 * Состояние экрана авторизации.
 * @param isLoading булева для проверки загрузки экрана
 * @param isSuccess булева для проверки успешности запуска экрана
 * @param errorMessage ошибка, если не откроется экран
 */
data class AuthUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)