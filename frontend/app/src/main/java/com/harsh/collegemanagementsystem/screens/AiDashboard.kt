package com.harsh.collegemanagementsystem.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.harsh.collegemanagementsystem.viewmodel.MainViewModel

@Composable
fun AiDashboard(viewModel: MainViewModel = viewModel()) {

    val data = viewModel.aiData

    LaunchedEffect(Unit) {
        viewModel.loadAi()
    }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("AI Analysis", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        data?.let {

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Score: ${it.performance}", style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Suggestion: ${it.suggestion}")
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Text("Performance Details:", style = MaterialTheme.typography.titleMedium)
                    Text("Risk Level: ${it.risk}", color = if (it.risk == "Low Risk") Color.Green else Color.Red)
                }
            }
        } ?: run {
            CircularProgressIndicator()
        }
    }
}
