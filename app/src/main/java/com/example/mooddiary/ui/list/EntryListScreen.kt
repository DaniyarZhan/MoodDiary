package com.example.mooddiary.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mooddiary.data.local.entity.MoodEntry

@Composable
fun EntryListScreen (
    viewModel: EntryListViewModel,
    onEntryActivity: (MoodEntry) -> Unit,
    onAddActivity: () -> Unit
) {
    val entries by viewModel.entries.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddActivity) {
                Text("+")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            items(entries) { entryWithTags ->
                val entry = entryWithTags.entry
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onEntryActivity(entry) }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Дата: ${entry.date}", style = MaterialTheme.typography.titleMedium)
                        Text("Настроение: ${entry.moodLevel}/5")
                        entry.note?.let { Text("Заметка: $it") }
                        if (entryWithTags.tags.isNotEmpty()) {
                            Spacer(Modifier.height(4.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                entryWithTags.tags.forEach { tag ->
                                    Text(
                                        "#${tag.name}",
                                        fontSize = 12.sp,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}