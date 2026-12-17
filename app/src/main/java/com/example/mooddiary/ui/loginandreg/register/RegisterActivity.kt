package com.example.mooddiary.ui.loginandreg.register

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mooddiary.data.repository.FirebaseAuthRepository
import com.example.mooddiary.ui.loginandreg.login.LoginActivity
import com.example.mooddiary.ui.theme.MoodDiaryTheme
import com.example.mooddiary.utils.AuthUtils
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay
import com.example.mooddiary.utils.SettingsManager

/**
 * Активность регистрационного окна
 */
class RegisterActivity : ComponentActivity() {

    /**
     * Метод для создания активности авторизации
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //Переменная для хранения репозитория авторизации Firebase
        val authRepository = FirebaseAuthRepository()
        setContent {
            val viewModel : RegisterViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return RegisterViewModel(authRepository) as T
                    }
                }
            )
            MoodDiaryTheme {
                RegisterScreen (
                    viewModel = viewModel,
                    onRegisterSuccess = {
                        onLoginActivity()
                        finish()
                    },
                    onNavigateToLogin = {
                        onLoginActivity()
                        finish()
                    }
                )
            }
        }
    }

    /**
     * Переопределенный метод для работы с медиаплеером
     */
    override fun onResume() {
        super.onResume()
        val userId = AuthUtils.currentUserId()
        if (SettingsManager.isMusicEnabled(this, userId))
            MediaPlay.start()
    }

    /**
     * Переопределенный метод для работы с медиаплеером
     */
    override fun onPause() {
        super.onPause()
        MediaPlay.pause()
    }

    /**
     * Метод для перехода в окно входа
     */
    fun onLoginActivity() {
        IntentActivities.intentHelper(this, LoginActivity::class.java)
    }
}