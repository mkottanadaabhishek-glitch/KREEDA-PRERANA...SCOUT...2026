package com.example.kreedascout.presentation.batchentry

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kreedascout.data.local.entity.AthleteEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BatchEntryScreen(
    students: List<AthleteEntity> = emptyList(), 
    onSaveBatch: (Map<Int, Float>) -> Unit = {}
) {
    var resultsMap by remember { mutableStateOf(mapOf<Int, String>()) }
    var selectedSport by remember { mutableStateOf("100m") }
    val sports = listOf("100m", "200m", "400m", "High Jump", "Long Jump")
    
    val isDistance = selectedSport == "High Jump" || selectedSport == "Long Jump"
    val unitLabel = if (isDistance) "Distance (m)" else "Time (s)"

    Scaffold(
        topBar = { TopAppBar(title = { Text("Batch Entry") }) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { 
                    val finalResults = resultsMap.mapValues { it.value.toFloatOrNull() ?: 0f }
                    onSaveBatch(finalResults) 
                }
            ) { Text("Save All") }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            ScrollableTabRow(
                selectedTabIndex = sports.indexOf(selectedSport),
                edgePadding = 8.dp,
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            ) {
                sports.forEach { sport ->
                    Tab(
                        selected = selectedSport == sport,
                        onClick = { 
                            selectedSport = sport 
                            resultsMap = emptyMap()
                        },
                        text = { Text(sport) }
                    )
                }
            }
            
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)
            ) {
                items(students) { student ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = student.name, fontSize = 18.sp)
                            Text(text = student.className, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        OutlinedTextField(
                            value = resultsMap[student.id] ?: "",
                            onValueChange = { newValue -> 
                                resultsMap = resultsMap.toMutableMap().apply { put(student.id, newValue) }
                            },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            modifier = Modifier.width(120.dp),
                            label = { Text(unitLabel) },
                            singleLine = true
                        )
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}
