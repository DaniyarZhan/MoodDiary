package com.example.mooddiary.ui.entry

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.example.mooddiary.data.local.entity.Tag
import java.time.ZoneId
import java.time.Instant

/**
 * Экран добавления записи о настроении.
 * @param viewModel Нужен для управления состоянием.
 * @param onNavigateBack Возврат в главное меню
 */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AddEntryScreen(
    viewModel: AddEntryViewModel,
    onNavigateBack: () -> Unit
) {
    //Сохраняет состояние
    val uiState by viewModel.uiState.collectAsState()

    val allTags by viewModel.allTags.collectAsState()

    //Сохраняет выбор показа календаря
    var showDatePicker by remember { mutableStateOf(false) }

    // Диалог успешного сохранения
    if (uiState.isSaved) {
        //Аналог MessageBox
        AlertDialog(
            //Запрос на закрытие
            onDismissRequest = { viewModel.resetUiState() },
            title = { Text("Успех!") },
            text = { Text("Запись о настроении сохранена.") },
            //Кнопка подтверждения
            confirmButton = {
                TextButton(onClick = {
                    viewModel.resetUiState()
                    onNavigateBack()
                }) {
                    Text("ОК")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )  {
        // Кнопка для открытия календаря
        OutlinedButton(
            onClick = { showDatePicker = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Дата: ${uiState.selectedDate}")
        }

        // Диалог выбора даты
        if (showDatePicker) {
            val datePickerState = rememberDatePickerState(
                initialSelectedDateMillis = uiState.selectedDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
            )
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton( onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val selectedDate = Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault()).toLocalDate()
                            viewModel.onDateChanged(selectedDate)
                        }
                        showDatePicker = false
                    }) {
                        Text("ОК")
                    }
                },
                dismissButton = {
                    TextButton( onClick = {
                        showDatePicker = false
                    }) {
                        Text("Отмена")
                    }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        Text(
            text = "Как ваше настроение?",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Выбор уровня настроения
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        )  {
            for (level in 1..5) {
                // Цвета для уровней настроения
                val color = when (level) {
                    1 -> Color(0xFFD32F2F) // Плохо
                    2 -> Color(0xFFFF9800) // Неплохо
                    3 -> Color(0xFFFFEB3B) // Нейтрально
                    4 -> Color(0xFF8BC34A) // Хорошо
                    5 -> Color(0xFF4CAF50) // Отлично
                    else -> Color.Gray
                }

                val isSelected = uiState.moodLevel == level
                val size = if (isSelected) 56.dp else 40.dp // Выбранный кружок больше

                //Кружок
                Box(
                    modifier = Modifier
                        .size(size)
                        .clip(CircleShape)
                        .background(color)
                        .clickable { viewModel.onMoodLevelChanged(level) },
                    contentAlignment = Alignment.Center
                ) {
                    if (isSelected) {
                        Text(
                            text = level.toString(),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }

        //Тот же Box, только имеет содержимое растягивается на всю выделенную площадь
        Spacer(modifier = Modifier.height(32.dp))

        // Поле для заметки
        OutlinedTextField(
            value = uiState.note, //поле заметки
            onValueChange = { viewModel.onNoteChanged(it) },
            label = { Text("Заметка") }, //Заголовок
            supportingText = { Text("что повлияло на настроение?")}, //Подсказка
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            placeholder = { Text("Например: хорошо погулял, сделал курсовую...") } //Полупрозрачное в поле
        )

        @Composable
        fun TagChips(
            tags: List<Tag>,
            selectedIds: Set<Long>,
            onToggle: (Long) -> Unit
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                tags.forEach { tag ->
                    FilterChip(
                        selected = tag.id in selectedIds,
                        onClick = { onToggle(tag.id) },
                        label = { Text(tag.name) }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(32.dp))

        // Отображение ошибки
        if (uiState.errorMessage != null) {
            Text(
                text = uiState.errorMessage!!,
                color = Color.Red,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        Spacer(Modifier.height(16.dp))
        Text("Что повлияло на настроение?", fontSize = 14.sp, color = MaterialTheme.colorScheme.onBackground)
        Spacer(Modifier.height(8.dp))
        TagChips(
            tags = allTags,
            selectedIds = uiState.selectedTagIds,
            onToggle = { viewModel.toggleTag(it) }
        )

        // Кнопка сохранения
        Button(
            onClick = { viewModel.saveEntry() },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            enabled = !uiState.isLoading // Блокируем во время загрузки
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(color = Color.White, modifier = Modifier.size(24.dp)) //круговой индикатор загрузки
            } else {
                Text("Сохранить", fontSize = 18.sp)
            }
        }
    }
}