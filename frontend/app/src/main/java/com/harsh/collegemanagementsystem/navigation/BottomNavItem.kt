package com.harsh.collegemanagementsystem.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem("home", "Home", Icons.Default.Home)
    object AI : BottomNavItem("ai_dash", "AI", Icons.Default.AutoAwesome)
    object Chat : BottomNavItem("chat_dash", "Chat", Icons.Default.Chat)
    object Profile : BottomNavItem("profile_dash", "Profile", Icons.Default.Person)
}
