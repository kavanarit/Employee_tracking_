package com.example.sush.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmployeeDashboardScreen(
    navController: NavController,
    onTasksClick: () -> Unit,
    onAnnouncementsClick: () -> Unit,
    onTrainingClick: () -> Unit,
    onAttendanceClick: () -> Unit,
    onLeaveClick: () -> Unit,
    onPayslipClick: () -> Unit,
    onProfileClick: () -> Unit,
    onMyPerformanceClick: () -> Unit,
    onMessagesClick: () -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Employee Dashboard") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ),
                actions = {
                    IconButton(onClick = {
                        FirebaseAuth.getInstance().signOut()
                        navController.navigate("welcome") { popUpTo(0) }
                    }) {
                        Icon(
                            Icons.Default.ExitToApp,
                            contentDescription = "Logout",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // SECTION: From HR
            Text(
                text = "From HR",
                style = MaterialTheme.typography.titleLarge
            )

            DashboardItem(
                title = "My Tasks",
                description = "Tasks assigned by HR",
                icon = Icons.Default.CheckCircle,
                onClick = onTasksClick
            )

            DashboardItem(
                title = "Announcements",
                description = "Company updates & notices",
                icon = Icons.Default.Notifications,
                onClick = onAnnouncementsClick
            )

            DashboardItem(
                title = "Training Assigned",
                description = "Training programs from HR",
                icon = Icons.Default.School,
                onClick = onTrainingClick
            )

            // SECTION: My Actions
            Text(
                text = "My Actions",
                style = MaterialTheme.typography.titleLarge
            )

            DashboardItem(
                title = "My Performance",
                description = "Review your performance",
                icon = Icons.Default.BarChart,
                onClick = onMyPerformanceClick
            )

            DashboardItem(
                title = "Attendance",
                description = "Check-in / Check-out",
                icon = Icons.Default.AccessTime,
                onClick = onAttendanceClick
            )

            DashboardItem(
                title = "Leave Requests",
                description = "Apply & track leave",
                icon = Icons.Default.DateRange,
                onClick = onLeaveClick
            )

            DashboardItem(
                title = "Payslips",
                description = "Salary details",
                icon = Icons.Default.Receipt,
                onClick = onPayslipClick
            )

            DashboardItem(
                title = "My Profile",
                description = "View & edit profile",
                icon = Icons.Default.Person,
                onClick = onProfileClick
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardItem(
    title: String,
    description: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = icon,
                contentDescription = title,
                modifier = Modifier.size(36.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(
                    description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
