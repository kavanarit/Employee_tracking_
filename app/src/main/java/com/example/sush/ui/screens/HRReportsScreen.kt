package com.example.sush.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sush.data.HRReport
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.CalendarToday

@Composable
fun HRReportsScreen(
    viewModel: HRReportsViewModel = viewModel(factory = HRReportsViewModel.provideFactory())
) {
    val reports by viewModel.getAllReports().collectAsState(initial = emptyList())
    var showDialog by remember { mutableStateOf(false) }
    var newReportTitle by remember { mutableStateOf("") }
    var newReportSummary by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4FF))
            .padding(16.dp)
    ) {
        Text(
            text = "HR Reports",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF1A73E8),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (reports.isEmpty()) {
            Text(
                text = "No reports generated yet.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray,
                modifier = Modifier.padding(top = 32.dp)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(reports) { report ->
                    ReportCard(report)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { showDialog = true },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Generate New Report")
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Generate New Report") },
            text = {
                Column {
                    OutlinedTextField(
                        value = newReportTitle,
                        onValueChange = { newReportTitle = it },
                        label = { Text("Report Title") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newReportSummary,
                        onValueChange = { newReportSummary = it },
                        label = { Text("Report Summary") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newReportTitle.isNotBlank()) {
                            viewModel.addReport(
                                HRReport(
                                    title = newReportTitle,
                                    summary = newReportSummary,
                                    generatedDate = LocalDateTime.now()
                                )
                            )
                            newReportTitle = ""
                            newReportSummary = ""
                            showDialog = false
                        }
                    }
                ) {
                    Text("Generate")
                }
            },
            dismissButton = {
                Button(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun ReportCard(report: HRReport) {
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

    // Gradient background
    val gradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFFBBDEFB), Color(0xFF90CAF9))
    )

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .background(gradient)
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Assessment, contentDescription = "Report", tint = Color(0xFF0D47A1))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = report.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFF0D47A1)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = report.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF1E88E5)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CalendarToday, contentDescription = "Generated On", tint = Color.Gray)
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Generated: ${report.generatedDate.format(formatter)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF1565C0)
                )
            }
        }
    }
}
