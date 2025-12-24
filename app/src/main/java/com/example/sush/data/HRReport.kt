package com.example.sush.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "hr_reports")
data class HRReport(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val generatedDate: LocalDateTime,
    val summary: String
)
