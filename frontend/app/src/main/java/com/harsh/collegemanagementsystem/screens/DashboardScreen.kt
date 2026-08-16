package com.harsh.collegemanagementsystem.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.harsh.collegemanagementsystem.components.FeatureGrid
import com.harsh.collegemanagementsystem.navigation.BottomNavigationBar
import com.harsh.collegemanagementsystem.viewmodel.DashboardState
import com.harsh.collegemanagementsystem.viewmodel.DashboardViewModel

@Composable
fun DashboardScreen(mainNavController: NavController, viewModel: DashboardViewModel = viewModel()) {
    
    val innerNavController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(innerNavController)
        }
    ) { padding ->

        NavHost(
            navController = innerNavController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {

            composable("home") { 
                HomeContent(mainNavController, viewModel) 
            }
            composable("ai_dash") { 
                AiDashboard() 
            }
            composable("chat_dash") { 
                ChatScreen() 
            }
            composable("profile_dash") { 
                ProfileScreen() 
            }
        }
    }
}

@Composable
fun HomeContent(navController: NavController, viewModel: DashboardViewModel) {
    val state = viewModel.state

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        when (state) {
            is DashboardState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is DashboardState.Success -> {
                val data = state.data

                Text(
                    text = "Welcome ${data.name}",
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE0B2)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Course: ${data.course}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Attendance: ${data.attendance}%",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                FeatureGrid(navController)
            }
            is DashboardState.Error -> {
                Text(text = state.message, color = Color.Red, modifier = Modifier.padding(16.dp))
            }
        }
    }
}
