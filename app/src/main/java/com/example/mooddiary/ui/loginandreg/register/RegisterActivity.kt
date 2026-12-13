package com.example.mooddiary.ui.loginandreg.register

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mooddiary.data.repository.FirebaseAuthRepository
import com.example.mooddiary.ui.loginandreg.login.LoginActivity
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay

/**
 * Активность регистрационного окна
 */
class RegisterActivity : AppCompatActivity() {

    /**
     * Метод для создания активности авторизации
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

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

    /**
     * Переопределенный метод для работы с медиаплеером
     */
    override fun onResume() {
        super.onResume()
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