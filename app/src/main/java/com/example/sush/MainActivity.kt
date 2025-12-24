package com.example.sush

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sush.data.AnnouncementViewModel
import com.example.sush.ui.employeetheme.EmployeeTheme
import com.example.sush.ui.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // enableEdgeToEdge() // Temporarily disabled to diagnose the issue
        setContent {
            EmployeeTheme {
                Surface {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "splash") {
                        composable("splash") {
                            SplashScreen(onTimeout = { navController.navigate("onboarding") })
                        }
                        composable("onboarding") {
                            OnboardingPagerScreen(onFinish = { navController.navigate("welcome") })
                        }
                        composable("welcome") {
                            WelcomeScreen(
                                onHrLoginClick = { navController.navigate("hr_login") },
                                onEmployeeLoginClick = { navController.navigate("employee_login") }
                            )
                        }
                        composable("hr_login") {
                            HRLoginScreen(
                                onLoginClick = { navController.navigate("hr_dashboard") },
                                onCreateAccountClick = { navController.navigate("hr_create_account") }
                            )
                        }
                        composable("employee_login") {
                            EmployeeLoginScreen(
                                onLoginClick = { navController.navigate("employee_dashboard") },
                                onCreateAccountClick = { navController.navigate("employee_create_account") }
                            )
                        }
                        composable("hr_create_account") {
                            HRCreateAccountScreen(
                                onAccountCreated = { navController.navigate("hr_login") }
                            )
                        }
                        composable("employee_create_account") {
                            EmployeeCreateAccountScreen(
                                onAccountCreated = { navController.navigate("employee_login") }
                            )
                        }
                        composable("hr_dashboard") { HRDashboardScreen(navController) }
                        composable("employee_dashboard") {
                            EmployeeDashboardScreen(
                                navController = navController,
                                onTasksClick = { navController.navigate("my_tasks") },
                                onAnnouncementsClick = { navController.navigate("announcements") },
                                onTrainingClick = { navController.navigate("training") },
                                onAttendanceClick = { navController.navigate("check_in_out") },
                                onLeaveClick = { navController.navigate(RequestLeave.route) },
                                onPayslipClick = { navController.navigate("payslip") },
                                onProfileClick = { navController.navigate("employee_profile") },
                                onMyPerformanceClick = { navController.navigate("my_performance") },
                                onMessagesClick = { navController.navigate("chat_list") }
                            )
                        }
                        composable("my_tasks") { MyTasksListScreen(onTaskClick = { navController.navigate("task_details") }) }
                        composable("my_performance") { MyPerformanceScreen() }
                        composable(Attendance.route) { HRAttendanceScreen() }
                        composable("attendance_calendar") { AttendanceCalendarScreen() }
                        composable("employee_profile") { 
                            val employeeViewModel: EmployeeViewModel = viewModel(factory = EmployeeViewModel.provideFactory())
                            EmployeeProfileScreen(employeeViewModel)
                        }
                        composable("employee_list") { EmployeeListScreen(onAddEmployeeClick = { navController.navigate("add_employee") }) }
                        composable("task_assignment") { TaskAssignmentForm(onTaskAssigned = { navController.navigate("hr_dashboard") }) }
                        composable("analytics_dashboard") { AnalyticsDashboardScreen() }
                        composable("settings") { EmployeeSettingsScreen() }
                        composable("add_employee") { AddEmployeeForm(onEmployeeAdded = { navController.navigate("employee_list") }) }
                        composable("performance_review") { PerformanceReviewScreen(onReviewSubmitted = { navController.navigate("hr_dashboard") }) }
                        composable("task_details") { TaskDetailsPage() }
                        composable("chat_list") { ChatListScreen(onChatClick = { navController.navigate("group_message") }) }
                        composable("group_message") { GroupMessageScreen(ChatGroup("Engineering Team", "")) }
                        composable("client_list") { ClientListScreen(navController) }
                        composable("employee_tracker_login") { EmployeeTrackerLoginScreen(navController) }
                        composable("attendance_tracking") { AttendanceTrackingScreen() }
                        composable("leave_record") { LeaveRecordScreen() }
                        composable("check_in_out") { CheckInCheckOutScreen() }
                        composable("leave_management") { LeaveManagementScreen() }
                        composable(RequestLeave.route) { LeaveRequestScreen(navController) }
                        composable("payslip") { PayslipScreen() }
                        composable("training") { TrainingScreen() }
                        composable("notifications") { NotificationsScreen() }
                        composable("total_employees") { TotalEmployeesScreen() }
                        composable("announcements") { AnnouncementsScreen() }
                        composable("create_announcement") {
                            val announcementViewModel: AnnouncementViewModel = viewModel(factory = AnnouncementViewModel.provideFactory())
                            CreateAnnouncementScreen(onAnnouncementCreated = { announcement ->
                                announcementViewModel.insert(announcement)
                                navController.popBackStack()
                            })
                        }

                        // Add other routes here
                        composable("payroll") { PayrollScreen() }
                        composable("recruitment") { RecruitmentScreen() }
                        composable("training_development") { TrainingDevelopmentScreen() }
                        composable("department_management") { DepartmentManagementScreen() }
                        composable("hr_reports") { HRReportsScreen() }
                    }
                }
            }
        }
    }
}
