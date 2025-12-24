package com.example.sush.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Assignment
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.ModelTraining
import androidx.compose.material.icons.outlined.Payment
import androidx.compose.material.icons.outlined.People
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.sush.data.Employee
import com.example.sush.ui.employeetheme.EmployeeTheme
import com.google.firebase.auth.FirebaseAuth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HRDashboardScreen(
    navController: NavController,
    viewModel: EmployeeViewModel = viewModel()
) {
    val employees by viewModel.getAllEmployees().collectAsState(initial = emptyList())
    var showMenu by remember { mutableStateOf(false) }

    val overviewItems = listOf(
        OverviewItemData("Total Employees", Icons.Outlined.People, "total_employees", employees.size.toString()),
        OverviewItemData("Add Employee", Icons.Default.Add, "add_employee"),
        OverviewItemData("Assign Task", Icons.Outlined.Assignment, "task_assignment"),
        OverviewItemData("Leave Management", Icons.Outlined.Assignment, LeaveManagement.route),
        OverviewItemData("Create Announcement", Icons.Outlined.Campaign, "create_announcement"),
        OverviewItemData("Performance Review", Icons.Default.Star, "performance_review"),
        OverviewItemData("Payroll", Icons.Outlined.Payment, "payroll"),
        OverviewItemData("Training & Development", Icons.Outlined.ModelTraining, "training_development"),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("HR Dashboard") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                actions = {
                    IconButton(onClick = {
                        FirebaseAuth.getInstance().signOut()
                        navController.navigate("welcome") { 
                            popUpTo("hr_dashboard") { inclusive = true }
                        }
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Logout", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                    IconButton(onClick = { showMenu = !showMenu }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Options", tint = MaterialTheme.colorScheme.onPrimary)
                    }
                    DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                        DropdownMenuItem(text = { Text("Recruitment") }, onClick = { navController.navigate(Recruitment.route) })
                        DropdownMenuItem(text = { Text("HR Reports") }, onClick = { navController.navigate(HRReports.route) })
                        DropdownMenuItem(text = { Text("Department Management") }, onClick = { navController.navigate(DepartmentManagement.route) })
                        DropdownMenuItem(text = { Text("Attendance") }, onClick = { navController.navigate(Attendance.route) })
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            OverviewSection(navController, overviewItems)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Employees", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(16.dp))
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                employees.forEach { employee ->
                    EmployeeRow(employee = employee)
                }
            }
        }
    }
}

data class OverviewItemData(val title: String, val icon: ImageVector, val route: String, val value: String? = null)

@Composable
fun OverviewSection(navController: NavController, items: List<OverviewItemData>) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        items.chunked(2).forEach { rowItems ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                rowItems.forEach { item ->
                    Box(modifier = Modifier.weight(1f)) {
                        OverviewCard(item.title, item.value, item.icon) {
                            navController.navigate(item.route)
                        }
                    }
                }
                if (rowItems.size < 2) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OverviewCard(title: String, value: String?, icon: ImageVector, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = title, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            if (value != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = value, style = MaterialTheme.typography.headlineMedium)
            }
        }
    }
}

@Composable
fun EmployeeRow(employee: Employee) {
    ListItem(
        headlineContent = { Text(employee.name, fontWeight = FontWeight.Bold) },
        supportingContent = { Text("Email: ${employee.email}") },
        trailingContent = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(
                            color = when (employee.status) {
                                "Active" -> Color.Green
                                "On Leave" -> Color.Yellow
                                else -> Color.Gray
                            },
                            shape = CircleShape
                        )
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = employee.department, style = MaterialTheme.typography.bodyMedium)
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun HRDashboardScreenPreview() {
    EmployeeTheme {
        HRDashboardScreen(rememberNavController())
    }
}
