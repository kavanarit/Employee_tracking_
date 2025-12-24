package com.example.sush.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface RecruitmentDao {
    @Transaction
    @Query("SELECT * FROM job_openings")
    fun getJobOpeningsWithApplicants(): Flow<List<JobOpeningWithApplicants>>

    @Insert
    suspend fun addJobOpening(jobOpening: JobOpening)

    @Insert
    suspend fun addApplicant(applicant: Applicant)
}
