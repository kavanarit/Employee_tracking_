package com.example.sush.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "performance_reviews")
data class PerformanceReview(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val employeeName: String,
    val reviewDate: String,
    val communication: Int,
    val teamwork: Int,
    val problemSolving: Int,
    val punctuality: Int,
    val qualityOfWork: Int,
    val remarks: String
)
