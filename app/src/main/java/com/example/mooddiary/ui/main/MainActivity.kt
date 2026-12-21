package com.example.mooddiary.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mooddiary.ui.loginandreg.login.LoginActivity
import com.example.mooddiary.ui.loginandreg.register.RegisterActivity
import com.example.mooddiary.ui.project.ProjectActivity
import com.example.mooddiary.ui.theme.MoodDiaryTheme
import com.example.mooddiary.utils.AuthUtils
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay
import com.example.mooddiary.utils.SettingsManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupMedia()
        enableEdgeToEdge()
        setContent {
            MoodDiaryTheme {
                MainScreen(
                    onRegisterActivity = {
                        onActivityRegister()
                    },
                    onLoginActivity = {
                        onActivityLogin()
                    },
                    onProjectActivity = {
                        onActivityProject()
                    }
                )
            }
        }
    }

    /**
     * Метод для включения медиаплеера
     */
    private fun setupMedia() {
        MediaPlay.init(this)
        val userId = AuthUtils.currentUserId()
        if (SettingsManager.isMusicEnabled(this, userId))
            MediaPlay.start()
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
     * Метод для уничтожения медиаплеера, при отключении приложении
     */
    override fun onDestroy() {
        super.onDestroy()
        if (isFinishing)
            MediaPlay.release()
    }

    /**
     * Метод для перехода в активность регистрации
     */
    fun onActivityRegister() {
        IntentActivities.intentHelper(this, RegisterActivity::class.java)
    }

    /**
     * Метод для перехода в активность авторизации
     */
    fun onActivityLogin() {
        IntentActivities.intentHelper(this, LoginActivity::class.java)
    }

    /**
     * Метод для перехода в активность регистрации
     */
    fun onActivityProject() {
        IntentActivities.intentHelper(this, ProjectActivity::class.java)
    }
}