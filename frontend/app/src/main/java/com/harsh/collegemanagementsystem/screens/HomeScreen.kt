package com.harsh.collegemanagementsystem.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.harsh.collegemanagementsystem.viewmodel.DashboardViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HomeScreen(navController: NavController, viewModel: DashboardViewModel = viewModel()) {
    DashboardScreen(navController, viewModel)
}
