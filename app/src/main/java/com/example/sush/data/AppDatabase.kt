package com.example.sush.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import java.time.LocalDateTime
import java.time.ZoneOffset

@Database(entities = [Employee::class, Department::class, EmployeePayroll::class, JobOpening::class, Applicant::class, TrainingProgram::class, HRReport::class, Announcement::class, Task::class, PerformanceReview::class, LeaveRequest::class, Payslip::class, AttendanceRecord::class], version = 19, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun employeeDao(): EmployeeDao
    abstract fun departmentDao(): DepartmentDao
    abstract fun payrollDao(): PayrollDao
    abstract fun recruitmentDao(): RecruitmentDao
    abstract fun trainingDao(): TrainingDao
    abstract fun hrReportDao(): HRReportDao
    abstract fun announcementDao(): AnnouncementDao
    abstract fun taskDao(): TaskDao
    abstract fun performanceReviewDao(): PerformanceReviewDao
    abstract fun leaveRequestDao(): LeaveRequestDao
    abstract fun payslipDao(): PayslipDao
    abstract fun attendanceDao(): AttendanceDao
}

class Converters {
    @TypeConverter
    fun fromTimestamp(value: Long?): LocalDateTime? {
        return value?.let { LocalDateTime.ofEpochSecond(it, 0, ZoneOffset.UTC) }
    }

    @TypeConverter
    fun dateToTimestamp(date: LocalDateTime?): Long? {
        return date?.toEpochSecond(ZoneOffset.UTC)
    }

    @TypeConverter
    fun fromString(value: String?): List<String>? {
        return value?.split(",")?.map { it.trim() }
    }

    @TypeConverter
    fun fromList(list: List<String>?): String? {
        return list?.joinToString(",")
    }
}
