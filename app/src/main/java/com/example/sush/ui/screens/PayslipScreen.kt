package com.example.sush.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sush.data.Payslip
import com.example.sush.data.PayslipViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PayslipScreen() {
    val viewModel: PayslipViewModel = viewModel(
        factory = PayslipViewModel.provideFactory()
    )
    val payslips by viewModel.allPayslips.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Payslip") }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(payslips) { payslip ->
                PayslipCard(payslip = payslip)
            }
        }
    }
}

@Composable
fun PayslipCard(payslip: Payslip) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Debug: ${payslip.employeeName} - ${payslip.employeeEmail}", color = Color.Red)
            SalarySummaryCard(payslip)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Earnings", style = MaterialTheme.typography.titleMedium)
            payslip.earnings.forEach { earning ->
                val parts = earning.split(":")
                SalaryItem(parts[0], parts[1])
            }
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            Text("Deductions", style = MaterialTheme.typography.titleMedium)
            payslip.deductions.forEach { deduction ->
                val parts = deduction.split(":")
                SalaryItem(parts[0], parts[1], isDeduction = true)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { /* Download payslip */ },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Download, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Download Payslip")
            }
        }
    }
}

@Composable
fun SalarySummaryCard(payslip: Payslip) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = payslip.period,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Net Salary",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = payslip.netSalary,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun SalaryItem(
    title: String,
    amount: String,
    isDeduction: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = amount,
            style = MaterialTheme.typography.bodyLarge,
            color = if (isDeduction)
                MaterialTheme.colorScheme.error
            else
                MaterialTheme.colorScheme.primary
        )
    }
}
