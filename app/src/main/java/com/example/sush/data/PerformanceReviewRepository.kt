package com.example.sush.data

import kotlinx.coroutines.flow.Flow

class PerformanceReviewRepository(private val performanceReviewDao: PerformanceReviewDao) {

    val allReviews: Flow<List<PerformanceReview>> = performanceReviewDao.getAllReviews()

    suspend fun insert(review: PerformanceReview) {
        performanceReviewDao.insert(review)
    }
}
