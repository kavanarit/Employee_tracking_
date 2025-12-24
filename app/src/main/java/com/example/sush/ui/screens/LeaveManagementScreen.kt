package com.example.sush.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sush.data.LeaveRequest
import com.example.sush.data.LeaveRequestViewModel

@Composable
fun LeaveManagementScreen(
    viewModel: LeaveRequestViewModel = viewModel(factory = LeaveRequestViewModel.provideFactory())
) {
    val leaveRequests by viewModel.allLeaveRequests.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Leave Management",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(leaveRequests) { request ->
                LeaveRequestCard(request) { newStatus ->
                    viewModel.update(request.copy(status = newStatus))
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaveRequestCard(request: LeaveRequest, onStatusChange: (String) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Employee: ${request.employeeName}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Type: ${request.leaveType}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "From: ${request.startDate} To: ${request.endDate}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Reason: ${request.reason}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Status: ${request.status}", style = MaterialTheme.typography.bodyMedium)

            if (request.status == "Pending") {
                Row(modifier = Modifier.padding(top = 8.dp)) {
                    Button(onClick = { onStatusChange("Approved") }) {
                        Text("Approve")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = { onStatusChange("Rejected") }) {
                        Text("Reject")
                    }
                }
            }
        }
    }
}
