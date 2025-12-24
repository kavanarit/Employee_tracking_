package com.example.sush.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sush.data.AttendanceRecord
import com.example.sush.data.AttendanceViewModel
import com.example.sush.ui.screens.EmployeeViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckInCheckOutScreen(
    attendanceViewModel: AttendanceViewModel = viewModel(factory = AttendanceViewModel.provideFactory()),
    employeeViewModel: EmployeeViewModel = viewModel(factory = EmployeeViewModel.provideFactory())
) {
    var status by remember { mutableStateOf("Checked Out") }
    var lastCheckInTime by remember { mutableStateOf<Long?>(null) }
    val attendanceLog by attendanceViewModel.allAttendanceRecords.collectAsState()
    val currentEmployee by employeeViewModel.currentEmployee.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Employee Attendance") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Welcome, ${currentEmployee?.name ?: "Employee"}!", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(16.dp))

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Current Status: $status", style = MaterialTheme.typography.titleLarge)
                    lastCheckInTime?.let {
                        Text("Last Check-in: ${formatTimestamp(it)}", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {
                        status = "Checked In"
                        val event = AttendanceRecord(
                            employeeName = currentEmployee?.name ?: "",
                            timestamp = System.currentTimeMillis(),
                            eventType = "CHECK_IN"
                        )
                        lastCheckInTime = event.timestamp
                        attendanceViewModel.insert(event)
                    },
                    enabled = status == "Checked Out"
                ) {
                    Text("Check In")
                }
                Button(
                    onClick = {
                        status = "Checked Out"
                        val event = AttendanceRecord(
                            employeeName = currentEmployee?.name ?: "",
                            timestamp = System.currentTimeMillis(),
                            eventType = "CHECK_OUT"
                        )
                        attendanceViewModel.insert(event)
                    },
                    enabled = status == "Checked In"
                ) {
                    Text("Check Out")
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text("Attendance Log", style = MaterialTheme.typography.headlineSmall)
            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                items(attendanceLog) { event ->
                    AttendanceLogItem(event)
                }
            }
        }
    }
}

@Composable
fun AttendanceLogItem(event: AttendanceRecord) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(if (event.eventType == "CHECK_IN") "Checked In" else "Checked Out")
            Text(formatTimestamp(event.timestamp))
        }
    }
}

private fun formatTimestamp(timestamp: Long): String {
    val sdf = SimpleDateFormat("hh:mm:ss a, dd/MM/yyyy", Locale.getDefault())
    return sdf.format(Date(timestamp))
}
