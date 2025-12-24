package com.example.sush.data

import kotlinx.coroutines.flow.Flow

class AttendanceRepository(private val attendanceDao: AttendanceDao) {

    val allAttendanceRecords: Flow<List<AttendanceRecord>> = attendanceDao.getAllAttendanceRecords()

    suspend fun insert(attendanceRecord: AttendanceRecord) {
        attendanceDao.insert(attendanceRecord)
    }
}
