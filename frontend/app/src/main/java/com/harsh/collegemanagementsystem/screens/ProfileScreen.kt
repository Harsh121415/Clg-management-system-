package com.harsh.collegemanagementsystem.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.harsh.collegemanagementsystem.viewmodel.ProfileViewModel

@Composable
fun ProfileScreen(viewModel: ProfileViewModel = viewModel()) {

    val data = viewModel.profile

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Profile", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        Card {

            Column(modifier = Modifier.padding(16.dp)) {

                Text("Name: ${data.name}")
                Text("ID: ${data.registrationId}")
                Text("Course: ${data.course}")
                Text("Email: ${data.email}")
            }
        }
    }
}
