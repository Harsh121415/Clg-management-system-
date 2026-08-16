package com.harsh.collegemanagementsystem.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.harsh.collegemanagementsystem.viewmodel.AiViewModel

@Composable
fun AiScreen(viewModel: AiViewModel = viewModel()) {

    var attendance by remember { mutableStateOf("") }
    var marks by remember { mutableStateOf("") }

    val result = viewModel.result

    Column(modifier = Modifier.padding(16.dp)) {

        Text("AI Performance Analyzer", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = attendance,
            onValueChange = { attendance = it },
            label = { Text("Attendance %") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = marks,
            onValueChange = { marks = it },
            label = { Text("Marks") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.analyze(
                    attendance.toIntOrNull() ?: 0,
                    marks.toIntOrNull() ?: 0
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Analyze")
        }

        Spacer(modifier = Modifier.height(24.dp))

        result?.let {

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {

                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        "Performance: ${it.performance}",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Suggestion: ${it.suggestion}")

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        "Risk: ${it.risk}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
