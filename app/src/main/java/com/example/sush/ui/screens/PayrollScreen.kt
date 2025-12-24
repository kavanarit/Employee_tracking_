package com.example.sush.ui.screens

import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sush.data.Employee
import com.example.sush.data.EmployeePayroll
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun PayrollScreen(
    viewModel: PayrollViewModel = viewModel(factory = PayrollViewModel.provideFactory())
) {
    val payrollList by viewModel.getAllPayrolls().collectAsState(initial = emptyList())
    var showDialog by remember { mutableStateOf(false) }
    val employees by viewModel.allEmployees.collectAsState(initial = emptyList())

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Payroll")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF0F4FF))
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Payroll Management",
                style = MaterialTheme.typography.headlineMedium,
                color = Color(0xFF1A73E8),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            if (payrollList.isEmpty()) {
                Text(
                    text = "No payroll records found.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 32.dp)
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(payrollList) { payroll ->
                        PayrollCard(payroll)
                    }
                }
            }
        }

        if (showDialog) {
            AddPayrollDialog(
                employees = employees,
                onDismiss = { showDialog = false },
                onSave = {
                    viewModel.addPayroll(it)
                    showDialog = false
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPayrollDialog(employees: List<Employee>, onDismiss: () -> Unit, onSave: (EmployeePayroll) -> Unit) {
    var selectedEmployee by remember { mutableStateOf<Employee?>(null) }
    var basicSalary by remember { mutableStateOf("") }
    var bonus by remember { mutableStateOf("") }
    var deductions by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Add Payroll", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))

                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    OutlinedTextField(
                        value = selectedEmployee?.name ?: "",
                        onValueChange = {},
                        label = { Text("Employee") },
                        readOnly = true,
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                        },
                        modifier = Modifier.menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        employees.forEach { employee ->
                            DropdownMenuItem(
                                text = { Text(employee.name) },
                                onClick = {
                                    selectedEmployee = employee
                                    expanded = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = basicSalary,
                    onValueChange = { basicSalary = it },
                    label = { Text("Basic Salary") }
                )
                OutlinedTextField(
                    value = bonus,
                    onValueChange = { bonus = it },
                    label = { Text("Bonus") }
                )
                OutlinedTextField(
                    value = deductions,
                    onValueChange = { deductions = it },
                    label = { Text("Deductions") }
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        val netPay = (basicSalary.toDoubleOrNull() ?: 0.0) +
                                (bonus.toDoubleOrNull() ?: 0.0) -
                                (deductions.toDoubleOrNull() ?: 0.0)
                        selectedEmployee?.let {
                            onSave(
                                EmployeePayroll(
                                    employeeName = it.name,
                                    employeeEmail = it.email,
                                    basicSalary = basicSalary.toDoubleOrNull() ?: 0.0,
                                    bonus = bonus.toDoubleOrNull() ?: 0.0,
                                    deductions = deductions.toDoubleOrNull() ?: 0.0,
                                    netPay = netPay,
                                    paymentDate = LocalDateTime.now()
                                )
                            )
                        }
                    }) {
                        Text("Save")
                    }
                }
            }
        }
    }
}


@Composable
fun PayrollCard(payroll: EmployeePayroll) {
    var expanded by remember { mutableStateOf(false) }
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    val interactionSource = remember { MutableInteractionSource() }

    // Gradient card background
    val gradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFFBBDEFB), Color(0xFF90CAF9))
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = { expanded = !expanded }
            ),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .background(gradient)
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, contentDescription = "Employee", tint = Color(0xFF0D47A1))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = payroll.employeeName,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFF0D47A1)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            if (expanded) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AttachMoney, contentDescription = "Salary", tint = Color(0xFF1E88E5))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Basic: ₹${payroll.basicSalary}", style = MaterialTheme.typography.bodyMedium)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AttachMoney, contentDescription = "Bonus", tint = Color(0xFF43A047))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Bonus: ₹${payroll.bonus}", style = MaterialTheme.typography.bodyMedium)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AttachMoney, contentDescription = "Deductions", tint = Color(0xFFE53935))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Deductions: ₹${payroll.deductions}", style = MaterialTheme.typography.bodyMedium)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CalendarToday, contentDescription = "Payment Date", tint = Color.Gray)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Paid on: ${payroll.paymentDate.format(formatter)}", style = MaterialTheme.typography.bodySmall)
                }

                Text(
                    text = "Net Pay: ₹${payroll.netPay}",
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFF1B5E20),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}
