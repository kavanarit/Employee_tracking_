package com.example.sush.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.sush.data.Department
import com.example.sush.data.DepartmentDao
import com.example.sush.data.Graph
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class DepartmentViewModel(private val departmentDao: DepartmentDao) : ViewModel() {

    fun getAllDepartments(): Flow<List<Department>> = departmentDao.getAllDepartments()

    fun addDepartment(department: Department) {
        viewModelScope.launch {
            departmentDao.addDepartment(department)
        }
    }

    companion object {
        fun provideFactory(): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return DepartmentViewModel(Graph.departmentDao) as T
            }
        }
    }
}
