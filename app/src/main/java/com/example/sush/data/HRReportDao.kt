package com.example.sush.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HRReportDao {
    @Insert
    suspend fun addReport(report: HRReport)

    @Query("SELECT * FROM hr_reports ORDER BY generatedDate DESC")
    fun getAllReports(): Flow<List<HRReport>>
}
