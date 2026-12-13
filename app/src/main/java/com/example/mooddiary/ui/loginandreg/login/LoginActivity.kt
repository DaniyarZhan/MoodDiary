package com.example.mooddiary.ui.loginandreg.login

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mooddiary.ui.home.HomeActivity
import com.example.mooddiary.data.repository.FirebaseAuthRepository
import com.example.mooddiary.ui.loginandreg.register.RegisterActivity
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay

/**
 * Активность авторизационного окна
 */
class LoginActivity : AppCompatActivity() {
    /**
     * Метод для создания активности авторизации
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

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