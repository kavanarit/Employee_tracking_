package com.example.sush.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "payslips")
data class Payslip(
    val employeeName: String,
    val employeeEmail: String,
    val period: String, // e.g., "September 2024"
    val netSalary: String,
    val earnings: List<String>, // e.g., ["Basic Pay:₹40,000", "HRA:₹15,000"]
    val deductions: List<String> // e.g., ["PF:₹3,000", "Tax:₹5,000"]
) {
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0
}
