package com.example.weekplanner.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.weekplanner.data.weekDays
import com.example.weekplanner.ui.components.DayItem

@Composable
fun DaysScreen(
    isDark: Boolean,
    onToggleTheme: (Boolean) -> Unit,
    onDayClick: (Int) -> Unit
) {
    Column(modifier = Modifier.statusBarsPadding().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Week Planner", style = MaterialTheme.typography.headlineMedium)
            Switch(checked = isDark, onCheckedChange = onToggleTheme)
        }

        weekDays.forEachIndexed { index, day ->
            DayItem(
                dayName = day,
                onClick = { onDayClick(index) },
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}