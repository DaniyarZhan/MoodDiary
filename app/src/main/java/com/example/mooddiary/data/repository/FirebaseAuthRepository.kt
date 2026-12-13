package com.example.mooddiary.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await

/**
 * Реализация репозитория авторизации с использованием Firebase Authentication.
 * @param auth Объект, созданный для работы с Firebase Authentication
 */
class FirebaseAuthRepository (
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) : IAuthRepository {

    /**
     * Реализация функции регистрации пользователя с помощью Firebase
     * @param email Почта, на основе которой создается аккаунт
     * @param password Пароль аккаунта, чтобы защитить данные от посторонниих лиц
     * @return Id пользователя или ошибку
     */
    override suspend fun register(email: String, password: String): Result<String> {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(email,password).await()
            val user : FirebaseUser? = authResult.user
            if (user != null) {
                Result.success(user.uid)
            } else {
                Result.failure(Exception("Не удалось создать пользователя"))
            }
        } catch (ex: Exception) {
            Result.failure(ex)
        }
    }

    /**
     * Реализация функции входа пользователя с помощью Firebase
     * @param email Почта, на основе которой создается аккаунт
     * @param password Пароль аккаунта, чтобы защитить данные от посторонниих лиц
     * @return Id пользователя или ошибку
     */
    override suspend fun login(email: String, password: String): Result<String> {
        return try {
            val authResult = auth.signInWithEmailAndPassword(email,password).await()
            val user : FirebaseUser? = authResult.user
            if (user != null) {
                Result.success(user.uid)
            } else {
                Result.failure(Exception("Не удалось войти в аккаунт пользователя"))
            }
        } catch (ex: Exception) {
            Result.failure(ex)
        }
    }

    /**
     * Реализация функции выхода из аккаунта
     */
    override fun logout() {
        auth.signOut()
    }

    /**
     * Реализация функции получения ID пользователя (uid - user identification)
     */
    override fun getCurrentUserId(): String? {
        return auth.currentUser?.uid
    }
}