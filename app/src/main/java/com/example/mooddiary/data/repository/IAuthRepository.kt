package com.example.mooddiary.data.repository

/**
 * Интерфейс для работы с авторизацией
 */
interface IAuthRepository {

    /**
     * Асинхронная функция для регистрации
     * @param email Почта, на основе которой создается аккаунт
     * @param password Пароль аккаунта, чтобы защитить данные от посторонниих лиц
     * @return Id пользователя или ошибку
     */
    suspend fun register(email: String, password: String) : Result<String>

    /**
     * Асинхронная функция для входа
     * @param email Почта, на основе которой работает аккаунт
     * @param password Пароль аккаунта, чтобы защитить данные от посторонниих лиц
     * @return Id пользователя или ошибку
     */
    suspend fun login(email: String, password: String) : Result<String>

    /**
     * Выполняет выход из аккаунта.
     */
    fun logout()

    /**
     * @return ID текущего авторизованного пользователя (или null).
     */
    fun getCurrentUserId(): String?

}