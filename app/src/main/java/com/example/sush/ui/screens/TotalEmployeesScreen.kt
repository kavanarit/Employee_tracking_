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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sush.data.Employee
import java.time.format.DateTimeFormatter

@Composable
fun TotalEmployeesScreen(
    viewModel: EmployeeViewModel = viewModel(factory = EmployeeViewModel.provideFactory())
) {
    val employees by viewModel.getAllEmployees().collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F4FF)) // soft blue background
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Total Employees",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF1A73E8), // vibrant blue heading
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (employees.isEmpty()) {
            Text(
                text = "No employees found.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray,
                modifier = Modifier.padding(top = 32.dp)
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(employees) { employee ->
                    EmployeeCard(employee)
                }
            }
        }
    }
}

@Composable
fun EmployeeCard(employee: Employee) {
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

    // Gradient background for cards
    val gradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFFBBDEFB), Color(0xFF90CAF9))
    )

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Column(
            modifier = Modifier
                .background(gradient)
                .padding(16.dp)
        ) {
            Text(
                text = employee.name,
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF0D47A1) // dark blue for name
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = "Email: ${employee.email}", style = MaterialTheme.typography.bodyMedium, color = Color(0xFF1E88E5))
            Text(text = "Phone: ${employee.phone}", style = MaterialTheme.typography.bodyMedium, color = Color(0xFF1E88E5))
            Text(text = "Department: ${employee.department}", style = MaterialTheme.typography.bodyMedium, color = Color(0xFF1E88E5))
            employee.createdAt?.let {
                Text(
                    text = "Created At: ${it.format(formatter)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF1565C0),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
