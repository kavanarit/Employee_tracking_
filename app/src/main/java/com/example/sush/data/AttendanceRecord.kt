package com.example.sush.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "attendance_records")
data class AttendanceRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val employeeName: String,
    val timestamp: Long,
    val eventType: String // "CHECK_IN" or "CHECK_OUT"
)
