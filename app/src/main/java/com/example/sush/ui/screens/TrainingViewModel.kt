package com.example.sush.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.sush.data.Graph
import com.example.sush.data.TrainingDao
import com.example.sush.data.TrainingProgram
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class TrainingViewModel(private val trainingDao: TrainingDao) : ViewModel() {

    fun getAllTrainingPrograms(): Flow<List<TrainingProgram>> = trainingDao.getAllTrainingPrograms()

    fun addTrainingProgram(program: TrainingProgram) {
        viewModelScope.launch {
            trainingDao.addTrainingProgram(program)
        }
    }

    companion object {
        fun provideFactory(): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return TrainingViewModel(Graph.trainingDao) as T
            }
        }
    }
}
