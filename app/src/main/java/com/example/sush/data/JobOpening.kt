package com.example.sush.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "job_openings")
data class JobOpening(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val position: String
)
