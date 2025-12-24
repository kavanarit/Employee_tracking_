package com.example.sush.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PerformanceReviewDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(review: PerformanceReview)

    @Query("SELECT * FROM performance_reviews ORDER BY reviewDate DESC")
    fun getAllReviews(): Flow<List<PerformanceReview>>
}
