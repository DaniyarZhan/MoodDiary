package com.example.mooddiary.ui.loginandreg.login

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mooddiary.data.repository.FirebaseAuthRepository
import com.example.mooddiary.ui.home.HomeActivity
import com.example.mooddiary.ui.loginandreg.register.RegisterActivity
import com.example.mooddiary.ui.theme.MoodDiaryTheme
import com.example.mooddiary.utils.AuthUtils
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay
import com.example.mooddiary.utils.SettingsManager

/**
 * Активность авторизационного окна
 */
class LoginActivity : ComponentActivity() {

    /**
     * Метод для создания активности авторизации
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //Переменная для хранения репозитория авторизации Firebase
        val authRepository = FirebaseAuthRepository()
        setContent {
            val viewModel : LoginViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return LoginViewModel(authRepository) as T
                    }
                }
            )
            MoodDiaryTheme {
                LoginScreen(
                    viewModel = viewModel,
                    onLoginSuccess = {
                        onHomeActivity()
                        finish()
                    },
                    onNavigateToRegister = {
                        onRegisterActivity()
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
     *  Метод для перехода в окно регистрации
     */
    private fun onRegisterActivity() {
        IntentActivities.intentHelper(this, RegisterActivity::class.java)
    }

    /**
     *  Метод для перехода в окно главного меню
     */
    private fun onHomeActivity() {
        IntentActivities.intentHelper(this, HomeActivity::class.java)
    }
}