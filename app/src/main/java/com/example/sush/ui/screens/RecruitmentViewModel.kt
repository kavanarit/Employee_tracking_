package com.example.sush.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.sush.data.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class RecruitmentViewModel(private val recruitmentDao: RecruitmentDao) : ViewModel() {

    fun getJobOpeningsWithApplicants(): Flow<List<JobOpeningWithApplicants>> = recruitmentDao.getJobOpeningsWithApplicants()

    fun addJobOpening(jobOpening: JobOpening) {
        viewModelScope.launch {
            recruitmentDao.addJobOpening(jobOpening)
        }
    }

    fun addApplicant(applicant: Applicant) {
        viewModelScope.launch {
            recruitmentDao.addApplicant(applicant)
        }
    }

    companion object {
        fun provideFactory(): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return RecruitmentViewModel(Graph.recruitmentDao) as T
            }
        }
    }
}
