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
import com.example.sush.data.TrainingProgram
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.School

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrainingDevelopmentScreen(
    viewModel: TrainingViewModel = viewModel(factory = TrainingViewModel.provideFactory())
) {
    val programs by viewModel.getAllTrainingPrograms().collectAsState(initial = emptyList())
    var showDialog by remember { mutableStateOf(false) }
    var newProgramTitle by remember { mutableStateOf("") }
    var newTrainerName by remember { mutableStateOf("") }
    var newDuration by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4FF))
            .padding(16.dp)
    ) {
        Text(
            text = "Training & Development",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF1A73E8),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (programs.isEmpty()) {
            Text(
                text = "No training programs available.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray,
                modifier = Modifier.padding(top = 32.dp)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(programs) { program ->
                    TrainingCard(program)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { showDialog = true },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Add Training Program")
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Add New Training Program") },
            text = {
                Column {
                    OutlinedTextField(
                        value = newProgramTitle,
                        onValueChange = { newProgramTitle = it },
                        label = { Text("Program Title") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newTrainerName,
                        onValueChange = { newTrainerName = it },
                        label = { Text("Trainer Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = newDuration,
                        onValueChange = { newDuration = it },
                        label = { Text("Duration") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newProgramTitle.isNotBlank()) {
                            viewModel.addTrainingProgram(
                                TrainingProgram(
                                    title = newProgramTitle,
                                    trainerName = newTrainerName,
                                    duration = newDuration,
                                    progressStatus = "Not Started"
                                )
                            )
                            showDialog = false
                        }
                    }
                ) {
                    Text("Add")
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrainingCard(program: TrainingProgram) {
    var expanded by remember { mutableStateOf(false) }

    // Gradient background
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
                Icon(Icons.Default.School, contentDescription = "Training", tint = Color(0xFF0D47A1))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = program.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFF0D47A1)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            if (expanded) {
                Text(
                    text = "Trainer: ${program.trainerName}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF1E88E5)
                )
                Text(
                    text = "Duration: ${program.duration}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF1E88E5)
                )
                Text(
                    text = "Enrolled: ${program.enrolledEmployees.size}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF1E88E5)
                )
                Text(
                    text = "Progress: ${program.progressStatus}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF1565C0)
                )
            }
        }
    }
}
