package com.example.sush.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "employee_payroll")
data class EmployeePayroll(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val employeeName: String,
    val employeeEmail: String,
    val basicSalary: Double,
    val bonus: Double,
    val deductions: Double,
    val netPay: Double,
    val paymentDate: LocalDateTime
)
