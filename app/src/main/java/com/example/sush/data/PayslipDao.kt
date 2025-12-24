package com.example.sush.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PayslipDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(payslip: Payslip)

    @Query("SELECT * FROM payslips ORDER BY period DESC")
    fun getAllPayslips(): Flow<List<Payslip>>

    @Query("SELECT * FROM payslips WHERE employeeEmail = :employeeEmail ORDER BY period DESC")
    fun getPayslipsByEmployeeEmail(employeeEmail: String): Flow<List<Payslip>>
}
