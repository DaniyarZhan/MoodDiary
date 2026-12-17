package com.example.mooddiary.ui.analytics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mooddiary.data.local.DatabaseProvider
import com.example.mooddiary.data.remote.MockRemoteDataSource
import com.example.mooddiary.data.repository.MoodRepositoryImplement
import com.example.mooddiary.ui.theme.MoodDiaryTheme
import com.example.mooddiary.utils.AuthUtils
import com.example.mooddiary.utils.MediaPlay
import com.example.mooddiary.utils.SettingsManager

/**
 * Активность окна аналитики
 */
class AnalyticsActivity : ComponentActivity() {

    /**
     * Метод для создания активности окна аналитики
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = DatabaseProvider.getDatabase(this)
        val repository = MoodRepositoryImplement(
            database.tagDao(),
            database.moodEntryDao(),
            MockRemoteDataSource()
        )

        setContent {
            val vm: AnalyticsViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return AnalyticsViewModel(repository) as T
                    }
                }
            )
            MoodDiaryTheme {
                AnalyticsScreen(viewModel = vm, onBack = { finish() })
            }
        }
    }

    /**
     * Переопределенный метод для работы с медиаплеером
     */
    override fun onResume() {
        super.onResume()
        val userId = AuthUtils.currentUserId()
        if (SettingsManager.isMusicEnabled(this, userId)) {
            MediaPlay.start()
        }
    }

    /**
     * Переопределенный метод для работы с медиаплеером
     */
    override fun onPause() {
        super.onPause()
        MediaPlay.pause()
    }
}