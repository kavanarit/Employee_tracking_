package com.example.sush.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttendanceCalendarScreen() {

    val presentDays = listOf(1, 2, 3, 6, 7, 10, 12)
    val absentDays = listOf(4, 8)

    val currentDate = LocalDate.now()
    val month = currentDate.month.getDisplayName(TextStyle.FULL, Locale.getDefault())
    val year = currentDate.year
    val today = currentDate.dayOfMonth
    val daysInMonth = currentDate.lengthOfMonth()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Attendance") }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.primary.copy(alpha = 0.05f),
                            Color.White
                        )
                    )
                )
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            Text(
                text = "$month $year",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )

            AttendanceLegend()

            Spacer(modifier = Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(7),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items((1..daysInMonth).toList()) { day ->
                    AttendanceDay(
                        day = day,
                        isPresent = presentDays.contains(day),
                        isAbsent = absentDays.contains(day),
                        isToday = day == today
                    )
                }
            }
        }
    }
}

@Composable
fun AttendanceLegend() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        LegendItem(color = Color(0xFF66BB6A), text = "Present")
        LegendItem(color = Color(0xFFEF5350), text = "Absent")
        LegendItem(color = MaterialTheme.colorScheme.primary, text = "Today")
    }
}

@Composable
fun LegendItem(color: Color, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(color, CircleShape)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = text, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun AttendanceDay(
    day: Int,
    isPresent: Boolean,
    isAbsent: Boolean,
    isToday: Boolean
) {
    val backgroundColor = when {
        isPresent -> Color(0xFF66BB6A).copy(alpha = 0.3f)
        isAbsent -> Color(0xFFEF5350).copy(alpha = 0.3f)
        else -> Color.Transparent
    }

    val borderColor = if (isToday) MaterialTheme.colorScheme.primary else Color.Transparent

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .background(backgroundColor, CircleShape)
            .border(2.dp, borderColor, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = day.toString(),
            fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal,
            color = when {
                isPresent -> Color.DarkGray
                isAbsent -> Color.DarkGray
                isToday -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.onSurface
            }
        )
    }
}
