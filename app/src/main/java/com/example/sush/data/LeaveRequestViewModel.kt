package com.example.sush.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LeaveRequestViewModel(private val repository: LeaveRequestRepository) : ViewModel() {

    val allLeaveRequests: StateFlow<List<LeaveRequest>> = repository.allLeaveRequests.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun insert(leaveRequest: LeaveRequest) = viewModelScope.launch {
        repository.insert(leaveRequest)
    }

    fun update(leaveRequest: LeaveRequest) = viewModelScope.launch {
        repository.update(leaveRequest)
    }

    companion object {
        fun provideFactory(): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return LeaveRequestViewModel(LeaveRequestRepository(Graph.leaveRequestDao)) as T
                }
            }
        }
    }
}
