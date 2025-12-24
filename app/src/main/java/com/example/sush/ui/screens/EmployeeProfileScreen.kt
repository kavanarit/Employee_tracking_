package com.example.sush.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sush.R
import com.example.sush.ui.employeetheme.EmployeeTheme

@Composable
fun EmployeeProfileScreen(viewModel: EmployeeViewModel = viewModel(factory = EmployeeViewModel.provideFactory())) {
    val employee by viewModel.currentEmployee.collectAsState()

    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        ProfileHeader(employee?.name ?: "", employee?.department ?: "", employee?.email ?: "")
        ProfileTabs(employee?.email ?: "", employee?.joiningDate ?: "", employee?.employmentType ?: "")
    }
}

@Composable
fun ProfileHeader(name: String, department: String, email: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.primaryContainer
                    )
                )
            )
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = "Profile Image",
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = name,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = department,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            AssistChip(
                onClick = {},
                label = { Text(email) },
                colors = AssistChipDefaults.assistChipColors(
                    containerColor = Color.White.copy(alpha = 0.2f),
                    labelColor = Color.White
                )
            )
        }
    }
}

@Composable
fun ProfileTabs(email: String, joinedDate: String, employmentType: String) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Overview", "Tasks", "Performance", "Training")

    Column(modifier = Modifier.padding(16.dp)) {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            indicator = {}
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            title,
                            fontWeight = if (selectedTab == index)
                                FontWeight.Bold else FontWeight.Normal
                        )
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            when (selectedTab) {
                0 -> OverviewTab(email, joinedDate, employmentType)
                1 -> TasksTab()
                2 -> PerformanceTab()
                3 -> TrainingTab()
            }
        }
    }
}

@Composable
fun OverviewTab(email: String, joinedDate: String, employmentType: String) {
    Column(modifier = Modifier.padding(20.dp)) {
        InfoRow("Email", email)
        InfoRow("Joined On", joinedDate)
        InfoRow("Employment Type", employmentType)
    }
}

@Composable
fun TasksTab() {
    Column(modifier = Modifier.padding(20.dp)) {
        Text("• Complete onboarding docs")
        Text("• Submit weekly report")
        Text("• Attend security training")
    }
}

@Composable
fun PerformanceTab() {
    Column(modifier = Modifier.padding(20.dp)) {
        InfoRow("Rating", "4.5 / 5")
        InfoRow("Last Review", "March 2025")
        InfoRow("Feedback", "Excellent performance")
    }
}

@Composable
fun TrainingTab() {
    Column(modifier = Modifier.padding(20.dp)) {
        Text("• Kotlin Advanced Course")
        Text("• Workplace Ethics Training")
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontWeight = FontWeight.Medium)
        Text(value, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Preview(showBackground = true)
@Composable
fun EmployeeProfileScreenPreview() {
    EmployeeTheme {
        EmployeeProfileScreen()
    }
}
