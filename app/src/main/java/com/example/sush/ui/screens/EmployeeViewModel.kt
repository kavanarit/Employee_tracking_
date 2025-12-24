package com.example.sush.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.sush.data.Employee
import com.example.sush.data.EmployeeDao
import com.example.sush.data.Graph
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class EmployeeViewModel(private val employeeDao: EmployeeDao = Graph.employeeDao) : ViewModel() {

    private val _currentEmployee = MutableStateFlow<Employee?>(null)
    val currentEmployee: StateFlow<Employee?> = _currentEmployee.asStateFlow()

    init {
        getCurrentEmployee()
    }

    private fun getCurrentEmployee() {
        viewModelScope.launch {
            val user = FirebaseAuth.getInstance().currentUser
            user?.email?.let {
                employeeDao.getEmployeeByEmail(it).collect {
                    _currentEmployee.value = it
                }
            }
        }
    }

    fun addEmployee(employee: Employee) {
        viewModelScope.launch {
            employeeDao.addEmployee(employee)
        }
    }

    fun getAllEmployees(): Flow<List<Employee>> {
        return employeeDao.getAllEmployees()
    }

    companion object {
        fun provideFactory(): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return EmployeeViewModel(Graph.employeeDao) as T
                }
            }
        }
    }
}
