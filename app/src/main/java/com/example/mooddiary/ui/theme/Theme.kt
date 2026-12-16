package com.example.mooddiary.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable


private val MoodDiaryColors = lightColorScheme(
    primary = AmberColor,
    onPrimary = BrownColor,
    secondary = CoralColor,
    onSecondary = WhiteColor,
    background = CreamColor,
    onBackground = MutedBrownColor,
    surface = WhiteColor,
    onSurface = BrownColor,
    error = SoftRedColor,
    onError = WhiteColor
)

@Composable
fun MoodDiaryTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MoodDiaryColors,
        content = content
    )
}

