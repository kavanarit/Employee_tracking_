package com.example.sush.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.example.sush.data.Department

@Composable
fun DepartmentManagementScreen(
    viewModel: DepartmentViewModel = viewModel(factory = DepartmentViewModel.provideFactory())
) {
    val departments by viewModel.getAllDepartments().collectAsState(initial = emptyList())
    var showDialog by remember { mutableStateOf(false) }
    var newDepartmentName by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4FF))
            .padding(16.dp)
    ) {
        Text(
            text = "Departments",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF1A73E8),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (departments.isEmpty()) {
            Text(
                text = "No departments found.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray,
                modifier = Modifier.padding(top = 32.dp)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(departments) { department ->
                    DepartmentCard(department)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { showDialog = true },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Add Department")
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Add New Department") },
            text = {
                OutlinedTextField(
                    value = newDepartmentName,
                    onValueChange = { newDepartmentName = it },
                    label = { Text("Department Name") },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newDepartmentName.isNotBlank()) {
                            viewModel.addDepartment(Department(name = newDepartmentName))
                            newDepartmentName = ""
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

@Composable
fun DepartmentCard(department: Department) {
    val gradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFFBBDEFB), Color(0xFF90CAF9))
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .background(gradient)
                .padding(16.dp)
        ) {
            Text(
                text = department.name,
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF0D47A1)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Employees: ${department.employeeCount}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF1E88E5)
            )
        }
    }
}
