package com.example.sush.ui.screens

import androidx.compose.foundation.background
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
import com.example.sush.data.JobOpeningWithApplicants
import java.time.format.DateTimeFormatter
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import com.example.sush.data.Applicant
import com.example.sush.data.JobOpening
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecruitmentScreen(
    viewModel: RecruitmentViewModel = viewModel(factory = RecruitmentViewModel.provideFactory())
) {
    val jobs by viewModel.getJobOpeningsWithApplicants().collectAsState(initial = emptyList())
    var showAddJobDialog by remember { mutableStateOf(false) }
    var newJobPosition by remember { mutableStateOf("") }

    var showAddApplicantDialog by remember { mutableStateOf<JobOpening?>(null) }
    var newApplicantName by remember { mutableStateOf("") }
    var newApplicantEmail by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4FF))
            .padding(16.dp)
    ) {
        Text(
            text = "Recruitment",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF1A73E8),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (jobs.isEmpty()) {
            Text(
                text = "No job openings found.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray,
                modifier = Modifier.padding(top = 32.dp)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(jobs) { job ->
                    JobOpeningCard(job) {
                        showAddApplicantDialog = job.jobOpening
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { showAddJobDialog = true },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Add Job Opening")
        }
    }

    if (showAddJobDialog) {
        AlertDialog(
            onDismissRequest = { showAddJobDialog = false },
            title = { Text("Add New Job Opening") },
            text = {
                OutlinedTextField(
                    value = newJobPosition,
                    onValueChange = { newJobPosition = it },
                    label = { Text("Job Position") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newJobPosition.isNotBlank()) {
                            viewModel.addJobOpening(JobOpening(position = newJobPosition))
                            newJobPosition = ""
                            showAddJobDialog = false
                        }
                    }
                ) {
                    Text("Add")
                }
            },
            dismissButton = {
                Button(onClick = { showAddJobDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    showAddApplicantDialog?.let { jobOpening ->
        AlertDialog(
            onDismissRequest = { showAddApplicantDialog = null },
            title = { Text("Add Applicant for ${jobOpening.position}") },
            text = {
                Column {
                    OutlinedTextField(
                        value = newApplicantName,
                        onValueChange = { newApplicantName = it },
                        label = { Text("Applicant Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newApplicantEmail,
                        onValueChange = { newApplicantEmail = it },
                        label = { Text("Applicant Email") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newApplicantName.isNotBlank() && newApplicantEmail.isNotBlank()) {
                            viewModel.addApplicant(
                                Applicant(
                                    jobOpeningId = jobOpening.id,
                                    name = newApplicantName,
                                    email = newApplicantEmail,
                                    appliedDate = LocalDateTime.now(),
                                    status = "Applied"
                                )
                            )
                            newApplicantName = ""
                            newApplicantEmail = ""
                            showAddApplicantDialog = null
                        }
                    }
                ) {
                    Text("Add")
                }
            },
            dismissButton = {
                Button(onClick = { showAddApplicantDialog = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobOpeningCard(job: JobOpeningWithApplicants, onAddApplicantClick: () -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    val gradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFFBBDEFB), Color(0xFF90CAF9))
    )

    Card(
        onClick = { expanded = !expanded },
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
                Icon(Icons.Default.Work, contentDescription = "Job", tint = Color(0xFF0D47A1))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = job.jobOpening.position,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFF0D47A1)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            if (expanded) {
                job.applicants.forEach { applicant ->
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, contentDescription = "Applicant", tint = Color(0xFF1E88E5))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("${applicant.name} - ${applicant.email}", style = MaterialTheme.typography.bodyMedium)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CalendarToday, contentDescription = "Applied On", tint = Color.Gray)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Applied: ${applicant.appliedDate.format(formatter)}", style = MaterialTheme.typography.bodySmall)
                    }
                    Text("Status: ${applicant.status}", style = MaterialTheme.typography.bodySmall, color = Color(0xFF1565C0))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onAddApplicantClick) {
                    Text("Add Applicant")
                }
            }
        }
    }
}
