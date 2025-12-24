package com.example.sush.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "employees")
data class Employee(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String,
    val phone: String,
    val department: String,
    val joiningDate: String,
    val employmentType: String,
    val status: String, // Add a status field
    val createdAt: LocalDateTime?
)
