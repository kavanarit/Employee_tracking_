package com.example.sush.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PayslipViewModel(private val repository: PayslipRepository) : ViewModel() {

    val allPayslips: StateFlow<List<Payslip>> = repository.allPayslips.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun insert(payslip: Payslip) = viewModelScope.launch {
        repository.insert(payslip)
    }

    companion object {
        fun provideFactory(): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return PayslipViewModel(PayslipRepository(Graph.payslipDao)) as T
                }
            }
        }
    }
}
