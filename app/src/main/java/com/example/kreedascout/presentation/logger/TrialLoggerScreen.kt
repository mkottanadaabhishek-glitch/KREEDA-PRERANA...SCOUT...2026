package com.example.kreedascout.presentation.logger

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TrialLoggerScreen(viewModel: TimerViewModel = viewModel()) {
    val time by viewModel.timeMillis.collectAsState()
    val isRunning by viewModel.isRunning.collectAsState()
    val laps by viewModel.laps.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(48.dp))
        
        Text(
            text = viewModel.formatTime(time),
            fontSize = 72.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFFFD700),
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(48.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { if (isRunning) viewModel.stop() else viewModel.start() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isRunning) Color(0xFFCF6679) else Color(0xFF03DAC6)
                ),
                modifier = Modifier.size(120.dp, 60.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(if (isRunning) "STOP" else "START", fontSize = 20.sp, color = Color.Black)
            }

            Button(
                onClick = { viewModel.lap() },
                enabled = isRunning,
                colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                modifier = Modifier.size(120.dp, 60.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("LAP", fontSize = 20.sp, color = Color.White)
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = { viewModel.reset() },
            modifier = Modifier.fillMaxWidth(0.6f).height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
        ) {
            Text("RESET", color = Color.White)
        }

        Spacer(modifier = Modifier.height(32.dp))

        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            itemsIndexed(laps.reversed()) { index, lapTime ->
                val displayIndex = laps.size - index
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Lap $displayIndex", color = Color.LightGray, fontSize = 18.sp)
                    Text(viewModel.formatTime(lapTime), color = Color.White, fontSize = 18.sp)
                }
                HorizontalDivider(color = Color.DarkGray)
            }
        }
    }
}
