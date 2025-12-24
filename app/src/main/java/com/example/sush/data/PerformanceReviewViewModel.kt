package com.example.sush.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PerformanceReviewViewModel(private val repository: PerformanceReviewRepository) : ViewModel() {

    val allReviews: StateFlow<List<PerformanceReview>> = repository.allReviews.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun insert(review: PerformanceReview) = viewModelScope.launch {
        repository.insert(review)
    }

    companion object {
        fun provideFactory(): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return PerformanceReviewViewModel(PerformanceReviewRepository(Graph.performanceReviewDao)) as T
                }
            }
        }
    }
}
