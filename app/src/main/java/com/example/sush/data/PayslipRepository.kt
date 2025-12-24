package com.example.sush.data

import kotlinx.coroutines.flow.Flow

class PayslipRepository(private val payslipDao: PayslipDao) {

    val allPayslips: Flow<List<Payslip>> = payslipDao.getAllPayslips()

    fun getPayslipsByEmployeeEmail(employeeEmail: String): Flow<List<Payslip>> {
        return payslipDao.getPayslipsByEmployeeEmail(employeeEmail)
    }

    suspend fun insert(payslip: Payslip) {
        payslipDao.insert(payslip)
    }
}
