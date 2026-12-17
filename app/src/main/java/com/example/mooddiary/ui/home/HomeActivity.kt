package com.example.mooddiary.ui.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mooddiary.ui.analytics.AnalyticsActivity
import com.example.mooddiary.ui.entry.AddEntryActivity
import com.example.mooddiary.ui.list.EntryListActivity
import com.example.mooddiary.ui.settings.SettingsActivity
import com.example.mooddiary.ui.theme.MoodDiaryTheme
import com.example.mooddiary.utils.AuthUtils
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay
import com.example.mooddiary.utils.SettingsManager

/**
 * Активность главного меню
 */
class HomeActivity : ComponentActivity() {

    /**
     * Метод для создания активности главного меню
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoodDiaryTheme {
                HomeScreen(
                    onAddEntry = {
                        IntentActivities.intentHelper(this, AddEntryActivity::class.java)
                    },
                    onViewEntries = {
                        IntentActivities.intentHelper(this, EntryListActivity::class.java)
                    },
                    onAnalytics = {
                        IntentActivities.intentHelper(this, AnalyticsActivity::class.java)
                    },
                    onSettings = {
                        IntentActivities.intentHelper(this, SettingsActivity::class.java)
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
}