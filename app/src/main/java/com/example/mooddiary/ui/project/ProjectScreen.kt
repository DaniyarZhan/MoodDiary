package com.example.mooddiary.ui.project

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Экран курсового проекта
 * @param goBack Событие перехода на активность главного меню
 */
@Composable
fun ProjectScreen(
    goBack: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp, 48.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(12.dp))
        Text(
            text = "О курсовом проекте",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        InfoCard(
            title = "Тема проекта",
            value = "«Личный дневник настроения»"
        )

        Spacer(Modifier.height(12.dp))

        InfoCard(
            title = "Исполнитель",
            value = "Жандаупов Данияр Ербулекович"
        )

        Spacer(Modifier.height(12.dp))

        InfoCard(
            title = "Учебное заведение",
            value = "Оренбургский колледж экономики и информатики"
        )

        Spacer(Modifier.height(12.dp))

        InfoCard(
            title = "Группа",
            value = "3пк1"
        )

        Spacer(Modifier.height(12.dp))

        InfoCard(
            title = "Руководитель",
            value = "Егурнова Елена Николаевна"
        )

        Spacer(Modifier.height(12.dp))

        InfoCard(
            title = "Год",
            value = "2026"
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = goBack,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Назад", fontSize = 16.sp)
        }
    }
}

@Composable
fun InfoCard(title: String, value: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Start
            )
        }
    }
}