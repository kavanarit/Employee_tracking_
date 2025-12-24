
package com.example.sush.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

data class Client(
    val id: String,
    var name: String,
    var contactPerson: String,
    var address: String,
    var assignedEmployees: List<String>
)

// Dummy data for employees
val employeeList = listOf("Alice", "Bob", "Charlie", "David", "Eve")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientListScreen(navController: NavController) {
    val clients = remember {
        listOf(
            Client("1", "Client A", "John Doe", "123 Main St", listOf("Alice", "Bob")),
            Client("2", "Client B", "Jane Smith", "456 Oak Ave", listOf("Charlie")),
            Client("3", "Client C", "Peter Jones", "789 Pine Ln", listOf("Alice", "David"))
        ).toMutableStateList()
    }
    var showAddClientDialog by remember { mutableStateOf(false) }
    var showEditClientDialog by remember { mutableStateOf<Client?>(null) }
    var showAssignEmployeeDialog by remember { mutableStateOf<Client?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Clients") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddClientDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add Client")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(clients) { client ->
                ClientCard(
                    client = client,
                    onEditClick = { showEditClientDialog = it },
                    onDeleteClick = { clients.remove(it) },
                    onAssignEmployeeClick = { showAssignEmployeeDialog = it },
                    onTrackAttendanceClick = { navController.navigate("employee_tracker_login") }
                )
            }
        }
    }

    if (showAddClientDialog) {
        AddEditClientDialog(
            onDismiss = { showAddClientDialog = false },
            onSave = { name, contact, address ->
                clients.add(Client((clients.size + 1).toString(), name, contact, address, emptyList()))
                showAddClientDialog = false
            }
        )
    }

    showEditClientDialog?.let { client ->
        AddEditClientDialog(
            client = client,
            onDismiss = { showEditClientDialog = null },
            onSave = { name, contact, address ->
                client.apply {
                    this.name = name
                    this.contactPerson = contact
                    this.address = address
                }
                showEditClientDialog = null
            }
        )
    }

    showAssignEmployeeDialog?.let { client ->
        AssignEmployeeDialog(
            client = client,
            onDismiss = { showAssignEmployeeDialog = null },
            onSave = { updatedEmployees ->
                client.assignedEmployees = updatedEmployees
                showAssignEmployeeDialog = null
            }
        )
    }
}

@Composable
fun ClientCard(
    client: Client,
    onEditClick: (Client) -> Unit,
    onDeleteClick: (Client) -> Unit,
    onAssignEmployeeClick: (Client) -> Unit,
    onTrackAttendanceClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = client.name, style = MaterialTheme.typography.headlineSmall)
                Box {
                    IconButton(onClick = { expanded = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "More options")
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        DropdownMenuItem(text = { Text("Edit") }, onClick = {
                            onEditClick(client)
                            expanded = false
                        })
                        DropdownMenuItem(text = { Text("Delete") }, onClick = {
                            onDeleteClick(client)
                            expanded = false
                        })
                        DropdownMenuItem(text = { Text("Assign Employee") }, onClick = {
                            onAssignEmployeeClick(client)
                            expanded = false
                        })
                        DropdownMenuItem(text = { Text("Track Attendance") }, onClick = {
                            onTrackAttendanceClick()
                            expanded = false
                        })
                        DropdownMenuItem(text = { Text("Generate Report") }, onClick = { expanded = false })
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Contact: ${client.contactPerson}", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Address: ${client.address}", style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Assigned Employees:", style = MaterialTheme.typography.bodyMedium)
            client.assignedEmployees.forEach { employee ->
                Text(text = "- $employee", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
fun AddEditClientDialog(
    client: Client? = null,
    onDismiss: () -> Unit,
    onSave: (name: String, contactPerson: String, address: String) -> Unit
) {
    var name by remember { mutableStateOf(client?.name ?: "") }
    var contactPerson by remember { mutableStateOf(client?.contactPerson ?: "") }
    var address by remember { mutableStateOf(client?.address ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (client == null) "Add Client" else "Edit Client") },
        text = {
            Column {
                TextField(value = name, onValueChange = { name = it }, label = { Text("Client Name") })
                Spacer(modifier = Modifier.height(8.dp))
                TextField(value = contactPerson, onValueChange = { contactPerson = it }, label = { Text("Contact Person") })
                Spacer(modifier = Modifier.height(8.dp))
                TextField(value = address, onValueChange = { address = it }, label = { Text("Address") })
            }
        },
        confirmButton = {
            Button(onClick = { onSave(name, contactPerson, address) }) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun AssignEmployeeDialog(
    client: Client,
    onDismiss: () -> Unit,
    onSave: (List<String>) -> Unit
) {
    val assignedEmployees = remember { client.assignedEmployees.toMutableStateList() }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Assign Employees to ${client.name}") },
        text = {
            LazyColumn {
                items(employeeList) { employee ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (assignedEmployees.contains(employee)) {
                                    assignedEmployees.remove(employee)
                                } else {
                                    assignedEmployees.add(employee)
                                }
                            }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Using a simple Text to show selection, for a real app use Checkbox
                        Text(
                            text = if (assignedEmployees.contains(employee)) "[x]" else "[ ]",
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(text = employee)
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = { onSave(assignedEmployees.toList()) }) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
