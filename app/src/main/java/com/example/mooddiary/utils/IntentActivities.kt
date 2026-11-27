package com.example.mooddiary.utils

import android.app.Activity
import android.content.Context
import android.content.Intent

/**
 * Обьект, созданный для обработки Intent
 */
object IntentActivities {

    /**
     * Метод для обработки обычных Intent переменных
     * @param context для передачи, из какой активности запускать
     * @param activityClass для передачи, в какую активность переходить
     */
    fun intentHelper(context: Context, activityClass: Class<out Activity>) {
        val intent = Intent(context, activityClass)
        context.startActivity(intent)
    }

}