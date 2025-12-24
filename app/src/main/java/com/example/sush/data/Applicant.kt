package com.example.sush.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(
    tableName = "applicants",
    foreignKeys = [
        ForeignKey(
            entity = JobOpening::class,
            parentColumns = ["id"],
            childColumns = ["jobOpeningId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["jobOpeningId"])]
)
data class Applicant(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val jobOpeningId: Int,
    val name: String,
    val email: String,
    val appliedDate: LocalDateTime,
    val status: String
)
