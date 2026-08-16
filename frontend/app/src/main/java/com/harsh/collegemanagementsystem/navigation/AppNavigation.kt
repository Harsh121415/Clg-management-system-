package com.harsh.collegemanagementsystem.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.harsh.collegemanagementsystem.screens.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("dashboard") {
            DashboardScreen(navController)
        }

        composable("attendance") {
            AttendanceScreen()
        }

        composable("result") {
            ResultScreen()
        }

        composable("notice") {
            NoticeScreen()
        }

        composable("complaint") {
            ComplaintScreen()
        }

        composable("payment") {
            PaymentScreen()
        }

        composable("ai") {
            AiDashboard()
        }

        composable("chat") {
            ChatScreen()
        }

        composable("analytics") {
            AnalyticsScreen()
        }

        composable("profile") {
            ProfileScreen()
        }

        composable("teacher") {
            TeacherScreen()
        }

        composable("admin") {
            AdminScreen()
        }
        composable("forgot") {
            ForgotPasswordScreen(navController)
        }
    }
}
