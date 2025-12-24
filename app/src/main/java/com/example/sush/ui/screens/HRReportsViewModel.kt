package com.example.sush.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.sush.data.Graph
import com.example.sush.data.HRReport
import com.example.sush.data.HRReportDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class HRReportsViewModel(private val hrReportDao: HRReportDao) : ViewModel() {

    fun getAllReports(): Flow<List<HRReport>> = hrReportDao.getAllReports()

    fun addReport(report: HRReport) {
        viewModelScope.launch {
            hrReportDao.addReport(report)
        }
    }

    companion object {
        fun provideFactory(): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return HRReportsViewModel(Graph.hrReportDao) as T
            }
        }
    }
}
