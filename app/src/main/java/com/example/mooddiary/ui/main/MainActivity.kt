package com.example.mooddiary.ui.main

import android.os.Bundle
import android.widget.Button
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.example.mooddiary.R
import com.example.mooddiary.ui.entry.AddEntryActivity
import com.example.mooddiary.ui.loginandreg.login.LoginActivity
import com.example.mooddiary.ui.loginandreg.register.RegisterActivity
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupMedia()

        setContent {
            MainScreen(
                onRegisterActivity = {
                    onActivityRegister()
                },
                onLoginActivity = {
                    onActivityLogin()
                }
            )
        }
        val btnTest = findViewById<Button>(R.id.btnTestEntry)
        btnTest?.setOnClickListener {
            IntentActivities.intentHelper(this, AddEntryActivity::class.java)
        }
    }

    /**
     * Метод для включения медиаплеера
     */
    private fun setupMedia() {
        MediaPlay.init(this)
        MediaPlay.start()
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
}