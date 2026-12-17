package com.example.mooddiary.ui.settings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.mooddiary.data.repository.FirebaseAuthRepository
import com.example.mooddiary.ui.main.MainActivity
import com.example.mooddiary.ui.theme.MoodDiaryTheme
import com.example.mooddiary.utils.AuthUtils
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay
import com.example.mooddiary.utils.SettingsManager

/**
 * Активность окна настроек
 */
class SettingsActivity : ComponentActivity() {
    /**
     * Метод для создания активности окна настроек
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val userId = AuthUtils.currentUserId()
        val initialMusicEnabled = SettingsManager.isMusicEnabled(this, userId)
        setContent {
            var musicEnabled by remember { mutableStateOf(initialMusicEnabled) }

            MoodDiaryTheme {
                SettingsScreen(
                    musicEnabled = musicEnabled,
                    onMusicEnabledChange = { enabled ->
                        musicEnabled = enabled
                        SettingsManager.setMusicEnabled(this, userId, enabled)
                        if (enabled) MediaPlay.start() else MediaPlay.pause()
                    },
                    onLogout = {
                        FirebaseAuthRepository().logout()
                        IntentActivities.intentLogOutHelper(this, MainActivity::class.java)
                        finish()
                    },
                    onBack = { finish() }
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
}