package com.harsh.collegemanagementsystem.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun FeatureGrid(navController: NavController) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item { 
            DashboardCard("Notice", Color(0xFF64B5F6)) {
                navController.navigate("notice")
            }
        }
        item { 
            DashboardCard("Pay Fee", Color(0xFFB0BEC5)) {
                navController.navigate("payment")
            }
        }
        item { 
            DashboardCard("Attendance", Color(0xFF4FC3F7)) {
                navController.navigate("attendance")
            }
        }
        item { 
            DashboardCard("Result", Color(0xFFFFF176)) {
                navController.navigate("result")
            }
        }
        item { 
            DashboardCard("Hostel", Color(0xFF81C784)) 
        }
        item { 
            DashboardCard("Complaint", Color(0xFFE57373)) {
                navController.navigate("complaint")
            }
        }
        item {
            DashboardCard("AI Analysis", Color.Magenta) {
                navController.navigate("ai")
            }
        }
        item {
            DashboardCard("Profile", Color.DarkGray) {
                navController.navigate("profile")
            }
        }
        item {
            DashboardCard("Teacher Panel", Color.Blue) {
                navController.navigate("teacher")
            }
        }
        item {
            DashboardCard("Admin Panel", Color.Black) {
                navController.navigate("admin")
            }
        }
    }
}
