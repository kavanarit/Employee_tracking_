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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.ShowChart
import androidx.compose.material3.Button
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.sush.ui.employeetheme.EmployeeTheme

// --- Main Screen Composable ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsDashboardScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Analytics Dashboard") },
                actions = {
                    IconButton(onClick = { /* No-op */ }) {
                        Icon(Icons.Default.Download, contentDescription = "Download")
                    }
                    IconButton(onClick = { /* No-op */ }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "More Options")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item { OverviewMetricsSection() }
            item { AttendanceTrendChart() }
            item { ProductivitySummaryChart() }
            item { VisitAnalyticsChart() }
            item { LeaderboardSection() }
            item { AlertsSection() }
            item { ReportButtons() }
        }
    }
}

// --- UI Sections ---
@Composable
fun OverviewMetricsSection() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OverviewMetricCard("Total Employees", "120", Modifier.weight(1f))
            OverviewMetricCard("Active Today", "45", Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OverviewMetricCard("Late Today", "12", Modifier.weight(1f))
            OverviewMetricCard("Total Clients", "20", Modifier.weight(1f))
        }
    }
}

@Composable
fun AttendanceTrendChart() {
    ChartPlaceholder(
        title = "Attendance Trend (Last 7 Days)",
        icon = Icons.Default.ShowChart
    ) {
        Text("Line Chart Placeholder", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun ProductivitySummaryChart() {
    ChartPlaceholder(
        title = "Employee Productivity Comparison",
        icon = Icons.Default.BarChart
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
             Text("Bar Chart Placeholder", style = MaterialTheme.typography.bodyLarge)
             Text("Employee A, B, C, D", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun VisitAnalyticsChart() {
    ChartPlaceholder(
        title = "Client Visit Distribution",
        icon = Icons.Default.PieChart
    ) {
         Column(horizontalAlignment = Alignment.CenterHorizontally) {
             Text("Donut Chart Placeholder", style = MaterialTheme.typography.bodyLarge)
             Text("40%, 30%, 20%, 10%", style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun LeaderboardSection() {
    val topEmployees = listOf(
        "Maria" to 12,
        "David" to 10,
        "Chloe" to 9
    )
    Column {
        Text("Top Employees", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(bottom = 8.dp))
        Card {
            Column {
                topEmployees.forEachIndexed { index, (name, visits) ->
                    LeaderboardItem(rank = index + 1, name = name, kpiValue = visits)
                }
            }
        }
    }
}

@Composable
fun AlertsSection() {
    val alerts = listOf(
        "GPS Off - Employee John",
        "Missing Checkout - Employee Sara",
        "Late Check-in - Alex"
    )
    Column {
        Text("Important Alerts", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(bottom = 8.dp))
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                alerts.forEach { alert ->
                    AlertItem(text = alert)
                }
            }
        }
    }
}

@Composable
fun ReportButtons() {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
        Button(onClick = { /* No-op */ }, modifier = Modifier.weight(1f)) {
            Icon(Icons.Default.ArrowDownward, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Monthly Report")
        }
        Button(onClick = { /* No-op */ }, modifier = Modifier.weight(1f)) {
            Icon(Icons.Default.ArrowDownward, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Attendance Summary")
        }
    }
}

// --- Reusable Components ---
@Composable
fun OverviewMetricCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.labelLarge)
            Text(text = value, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ChartPlaceholder(
    title: String,
    icon: ImageVector,
    content: @Composable () -> Unit
) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 8.dp)) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
            Spacer(modifier = Modifier.width(8.dp))
            Text(title, style = MaterialTheme.typography.headlineSmall)
        }
        Card(
            modifier = Modifier.fillMaxWidth().height(200.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                content()
            }
        }
    }
}

@Composable
fun LeaderboardItem(rank: Int, name: String, kpiValue: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "#$rank",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.width(40.dp)
            )
            Text(name, style = MaterialTheme.typography.bodyLarge)
        }
        Text("Visits: $kpiValue", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
    }
}

@Composable
fun AlertItem(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Notifications,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.onErrorContainer
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onErrorContainer
        )
    }
}

// --- Preview ---
@Preview(showBackground = true)
@Composable
fun AnalyticsDashboardScreenPreview() {
    EmployeeTheme {
        AnalyticsDashboardScreen()
    }
}
