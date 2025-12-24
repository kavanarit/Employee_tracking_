package com.example.sush.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PayrollDao {
    @Insert
    suspend fun addPayroll(payroll: EmployeePayroll)

    @Query("SELECT * FROM employee_payroll ORDER BY paymentDate DESC")
    fun getAllPayrolls(): Flow<List<EmployeePayroll>>
}
