package com.example.mooddiary.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.mooddiary.R

val titleTextStyle = TextStyle(
    fontFamily = FontFamily(
        Font(R.font.butcherman)
    ),
    fontSize = 32.sp,
    fontWeight = FontWeight.Bold,
    fontStyle = FontStyle.Italic,
    color = TitleTextColor
)
