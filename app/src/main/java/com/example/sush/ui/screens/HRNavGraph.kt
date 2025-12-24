package com.example.sush.ui.screens

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.sush.data.PerformanceReviewViewModel
import com.example.sush.data.TaskViewModel

@Composable
fun HRNavGraph(navController: NavHostController) {
    val taskViewModel: TaskViewModel = viewModel(factory = TaskViewModel.provideFactory())
    val employeeViewModel: EmployeeViewModel = viewModel(factory = EmployeeViewModel.provideFactory())
    val performanceReviewViewModel: PerformanceReviewViewModel = viewModel(factory = PerformanceReviewViewModel.provideFactory())

    NavHost(navController = navController, startDestination = "hr_dashboard") {
        composable("hr_dashboard"){
            HRDashboardScreen(navController)
        }
        composable(EmployeeList.route) {
            EmployeeListScreen(onAddEmployeeClick = {
                navController.navigate(AddEmployee.route)
            })
        }
        composable(AddEmployee.route) {
            AddEmployeeForm(onEmployeeAdded = { employee ->
                employeeViewModel.addEmployee(employee)
                navController.popBackStack()
            })
        }
        composable(AssignTask.route) {
            TaskAssignmentForm(onTaskAssigned = { task ->
                taskViewModel.insert(task)
                navController.popBackStack()
            })
        }
        composable(PerformanceReview.route) {
            PerformanceReviewScreen(onReviewSubmitted = { review ->
                performanceReviewViewModel.insert(review)
                navController.popBackStack()
            })
        }
        composable(TotalEmployees.route) {
            TotalEmployeesScreen()
        }
        composable(Attendance.route) {
            // Add your composable here
        }
        composable(LeaveManagement.route) {
            LeaveManagementScreen()
        }
        composable(Payroll.route) {
            // Add your composable here
        }
        composable(Recruitment.route) {
            RecruitmentScreen()
        }
        composable(Onboarding.route) {
            // Add your composable here
        }
        composable(TrainingDevelopment.route) {
            TrainingDevelopmentScreen()
        }
        composable(DepartmentManagement.route) {
            // Add your composable here
        }
        composable(HRReports.route) {
            // Add your composable here
        }
    }
}
