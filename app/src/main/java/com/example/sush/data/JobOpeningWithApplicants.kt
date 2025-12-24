package com.example.sush.data

import androidx.room.Embedded
import androidx.room.Relation

data class JobOpeningWithApplicants(
    @Embedded val jobOpening: JobOpening,
    @Relation(
        parentColumn = "id",
        entityColumn = "jobOpeningId"
    )
    val applicants: List<Applicant>
)
