package com.example.mooddiary.ui.home

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.example.mooddiary.ui.entry.AddEntryActivity
import com.example.mooddiary.utils.IntentActivities
import com.example.mooddiary.utils.MediaPlay

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HomeScreen(
                onAddEntry = {
                    IntentActivities.intentHelper(this, AddEntryActivity::class.java)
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
}