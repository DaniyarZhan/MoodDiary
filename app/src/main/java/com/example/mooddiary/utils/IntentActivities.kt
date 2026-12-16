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

    fun intentParamHelper(context: Context, activityClass: Class<out Activity>, name: String, value: Long) {
        val intent = Intent(context, activityClass)
        intent.putExtra(name, value)
        context.startActivity(intent)
    }

    fun intentLogOutHelper(context: Context, activityClass: Class<out Activity>) {
        val intent = Intent(context, activityClass)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        context.startActivity(intent)
    }

}