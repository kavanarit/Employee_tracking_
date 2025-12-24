package com.example.sush.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LeaveRecordState(
    val leaveRecords: List<LeaveRecord> = emptyList()
)

class LeaveRecordViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LeaveRecordState())
    val uiState: StateFlow<LeaveRecordState> = _uiState.asStateFlow()

    init {
        fetchLeaveRecords()
    }

    private fun fetchLeaveRecords() {
        // In a real app, you would fetch this from a repository or data source
        viewModelScope.launch {
            val records = listOf(
                LeaveRecord("1", "Alice", "2024-08-01", "2024-08-03", "Vacation", "Pending"),
                LeaveRecord("2", "Bob", "2024-08-02", "2024-08-02", "Sick Leave", "Pending"),
                LeaveRecord("3", "Charlie", "2024-08-05", "2024-08-07", "Personal", "Approved")
            )
            _uiState.value = LeaveRecordState(leaveRecords = records)
        }
    }

    fun updateLeaveStatus(recordId: String, newStatus: String) {
        _uiState.update { currentState ->
            val updatedRecords = currentState.leaveRecords.map { record ->
                if (record.id == recordId) {
                    record.copy(status = newStatus)
                } else {
                    record
                }
            }
            currentState.copy(leaveRecords = updatedRecords)
        }
    }
}
