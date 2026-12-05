package com.example.weekplanner.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weekplanner.data.todayIndex
import com.example.weekplanner.data.weekDays
import com.example.weekplanner.ui.components.DayItem

@Composable
fun DaysScreen(
    isDark: Boolean,
    onToggleTheme: (Boolean) -> Unit,
    onTipsClick: () -> Unit,
    onPomodoroClick: () -> Unit,
    onSavedClick: () -> Unit,
    onDayClick: (Int) -> Unit
) {
    val today = remember { todayIndex() }

    Column(
        modifier = Modifier
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Week Planner",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = if (isDark) "Dark" else "Light",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Switch(checked = isDark, onCheckedChange = onToggleTheme)
            }
        }

        weekDays.forEachIndexed { index, day ->
            DayItem(
                dayName = day,
                onClick = { onDayClick(index) },
                modifier = Modifier.padding(top = 8.dp),
                isToday = index == today
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = onTipsClick, modifier = Modifier.weight(1f)) { Text("Tips") }
            Button(onClick = onPomodoroClick, modifier = Modifier.weight(1f)) { Text("Timer") }
            Button(onClick = onSavedClick, modifier = Modifier.weight(1f)) { Text("Saved") }
        }
    }
}