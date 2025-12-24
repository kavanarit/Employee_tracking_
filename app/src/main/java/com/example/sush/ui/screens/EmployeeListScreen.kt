package com.example.sush.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.sush.ui.employeetheme.EmployeeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeListScreen(onAddEmployeeClick: () -> Unit) {
    Scaffold(
        topBar = {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Employees", style = MaterialTheme.typography.headlineMedium)
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddEmployeeClick) {
                Icon(Icons.Default.Add, contentDescription = "Add Employee")
            }
        }
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyColumn(modifier = Modifier.padding(horizontal = 16.dp)) {
                item {
                    SearchBar()
                    Spacer(modifier = Modifier.height(8.dp))
                    DepartmentFilterChips()
                    Spacer(modifier = Modifier.height(16.dp))
                }
                employeeList()
            }
        }
    }
}

@Composable
fun SearchBar() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Search Employees") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search Icon") },
        modifier = Modifier.fillMaxWidth()
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DepartmentFilterChips() {
    val departments = listOf("All", "Engineering", "HR", "Design", "Marketing")
    var selectedDepartment by remember { mutableStateOf(departments.first()) }

    LazyRow(modifier = Modifier.fillMaxWidth()) {
        items(departments) { department ->
            FilterChip(
                modifier = Modifier.padding(end = 8.dp),
                selected = department == selectedDepartment,
                onClick = { selectedDepartment = department },
                label = { Text(department) }
            )
        }
    }
}

fun LazyListScope.employeeList() {
    val employees = List(10) { index ->
        "Employee ${index + 1}" to "Role ${index + 1}"
    }
    items(employees) { (name, role) ->
        EmployeeCard(name = name, role = role, rating = (80..99).random())
    }
}

@Composable
fun EmployeeCard(name: String, role: String, rating: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(name, style = MaterialTheme.typography.titleMedium)
                Text(role, style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text("$rating%", style = MaterialTheme.typography.titleLarge)
        }
    }
}


@Preview(showBackground = true)
@Composable
fun EmployeeListScreenPreview() {
    EmployeeTheme {
        EmployeeListScreen(onAddEmployeeClick = {})
    }
}
