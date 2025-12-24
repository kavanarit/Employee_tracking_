package com.example.sush.ui.screens

interface HRDestinations {
    val route: String
}

/* Employee management */
object EmployeeList : HRDestinations {
    override val route = "employee_list"
}

object AddEmployee : HRDestinations {
    override val route = "add_employee"
}

object TotalEmployees : HRDestinations {
    override val route = "total_employees"
}

/* Work & tasks */
object AssignTask : HRDestinations {
    override val route = "assign_task"
}

/* Attendance & leave */
object Attendance : HRDestinations {
    override val route = "attendance"
}

object LeaveManagement : HRDestinations {
    override val route = "leave_management"
}

object RequestLeave : HRDestinations {
    override val route = "request_leave"
}

/* Performance Management System (PMS) */
object PerformanceReview : HRDestinations {
    override val route = "performance_review"
}

/* Payroll */
object Payroll : HRDestinations {
    override val route = "payroll"
}

/* Recruitment & onboarding */
object Recruitment : HRDestinations {
    override val route = "recruitment"
}

object Onboarding : HRDestinations {
    override val route = "onboarding"
}

/* Training */
object TrainingDevelopment : HRDestinations {
    override val route = "training_development"
}

/* Organization structure */
object DepartmentManagement : HRDestinations {
    override val route = "department_management"
}

/* Reports & analytics */
object HRReports : HRDestinations {
    override val route = "hr_reports"
}
