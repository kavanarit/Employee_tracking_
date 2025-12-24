package com.example.sush.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.sush.data.Employee
import com.example.sush.data.EmployeePayroll
import com.example.sush.data.Graph
import com.example.sush.data.PayrollDao
import com.example.sush.data.Payslip
import com.example.sush.data.PayslipDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

class PayrollViewModel(private val payrollDao: PayrollDao, private val payslipDao: PayslipDao) : ViewModel() {

    fun getAllPayrolls(): Flow<List<EmployeePayroll>> = payrollDao.getAllPayrolls()

    val allEmployees: Flow<List<Employee>> = Graph.employeeDao.getAllEmployees()

    fun addPayroll(payroll: EmployeePayroll) {
        viewModelScope.launch {
            payrollDao.addPayroll(payroll)

            val earnings = listOf(
                "Basic Pay:₹${payroll.basicSalary}",
                "Bonus:₹${payroll.bonus}"
            )
            val deductions = listOf("Deductions:₹${payroll.deductions}")

            val payslip = Payslip(
                employeeName = payroll.employeeName,
                employeeEmail = payroll.employeeEmail,
                period = payroll.paymentDate.format(DateTimeFormatter.ofPattern("MMMM yyyy")),
                netSalary = "₹${payroll.netPay}",
                earnings = earnings,
                deductions = deductions
            )
            payslipDao.insert(payslip)
        }
    }

    companion object {
        fun provideFactory(): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return PayrollViewModel(Graph.payrollDao, Graph.payslipDao) as T
            }
        }
    }
}
