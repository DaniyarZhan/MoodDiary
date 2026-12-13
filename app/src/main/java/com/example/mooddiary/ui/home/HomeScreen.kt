package com.example.mooddiary.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.*

@Composable
fun HomeScreen(onAddEntry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Главный экран", fontSize = 32.sp)
        Spacer(modifier = Modifier.height(32.dp))
        Button(onClick = onAddEntry) {
            Text("Добавить запись о настроении")
        }
    }
}