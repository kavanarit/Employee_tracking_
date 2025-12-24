package com.example.sush.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LeaveRequestDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(leaveRequest: LeaveRequest)

    @Update
    suspend fun update(leaveRequest: LeaveRequest)

    @Query("SELECT * FROM leave_requests ORDER BY startDate DESC")
    fun getAllLeaveRequests(): Flow<List<LeaveRequest>>
}
