package com.example.sush.data

import android.content.Context
import androidx.room.Room

object Graph {
    lateinit var database: AppDatabase
        private set

    val employeeDao: EmployeeDao
        get() = database.employeeDao()

    val departmentDao: DepartmentDao
        get() = database.departmentDao()

    val payrollDao: PayrollDao
        get() = database.payrollDao()

    val payslipDao: PayslipDao
        get() = database.payslipDao()
    
    val recruitmentDao: RecruitmentDao
        get() = database.recruitmentDao()

    val trainingDao: TrainingDao
        get() = database.trainingDao()
    
    val hrReportDao: HRReportDao
        get() = database.hrReportDao()

    val announcementDao: AnnouncementDao
        get() = database.announcementDao()

    val leaveRequestDao: LeaveRequestDao
        get() = database.leaveRequestDao()

    val performanceReviewDao: PerformanceReviewDao
        get() = database.performanceReviewDao()

    val taskDao: TaskDao
        get() = database.taskDao()

    val attendanceDao: AttendanceDao
        get() = database.attendanceDao()

    fun provide(context: Context) {
        database = Room.databaseBuilder(context, AppDatabase::class.java, "sush.db")
            .fallbackToDestructiveMigration()
            .build()
    }
}
