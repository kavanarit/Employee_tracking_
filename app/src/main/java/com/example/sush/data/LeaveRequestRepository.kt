package com.example.sush.data

import kotlinx.coroutines.flow.Flow

class LeaveRequestRepository(private val leaveRequestDao: LeaveRequestDao) {

    val allLeaveRequests: Flow<List<LeaveRequest>> = leaveRequestDao.getAllLeaveRequests()

    suspend fun insert(leaveRequest: LeaveRequest) {
        leaveRequestDao.insert(leaveRequest)
    }

    suspend fun update(leaveRequest: LeaveRequest) {
        leaveRequestDao.update(leaveRequest)
    }
}
