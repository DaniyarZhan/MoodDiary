package com.example.mooddiary.utils

import com.google.firebase.auth.FirebaseAuth

/**
 * Утилита для получения ID текущего авторизованного пользователя.
 */
object AuthUtils {
    fun currentUserId(): String? = FirebaseAuth.getInstance().currentUser?.uid
}