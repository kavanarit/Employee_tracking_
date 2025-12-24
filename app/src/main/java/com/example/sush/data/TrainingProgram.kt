package com.example.sush.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "training_programs")
data class TrainingProgram(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val trainerName: String,
    val duration: String,
    val enrolledEmployees: List<String> = emptyList(),
    val progressStatus: String
)
