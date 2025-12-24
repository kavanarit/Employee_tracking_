
package com.example.sush.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AttendanceTrackingScreen() {
    var attendanceStatus by remember { mutableStateOf("Checked-out") }
    var lastActionTime by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Attendance Tracking") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Status: $attendanceStatus", style = MaterialTheme.typography.headlineMedium)
            lastActionTime?.let {
                Text("Last action at: $it")
            }
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = {
                    attendanceStatus = "Checked-in"
                    lastActionTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = attendanceStatus == "Checked-out"
            ) {
                Text("Check-in")
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    attendanceStatus = "Checked-out"
                    lastActionTime = SimpleDateFormat("hh:mm a", Locale.getDefault()).format(Date())
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = attendanceStatus == "Checked-in"
            ) {
                Text("Check-out")
            }
        }
    }
}
