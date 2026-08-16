package com.harsh.collegemanagementsystem.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.harsh.collegemanagementsystem.model.ComplaintState
import com.harsh.collegemanagementsystem.viewmodel.ComplaintViewModel

@Composable
fun ComplaintScreen(viewModel: ComplaintViewModel = viewModel()) {

    val state = viewModel.state
    var issue by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Complaint System", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        // 📝 Input
        OutlinedTextField(
            value = issue,
            onValueChange = { issue = it },
            label = { Text("Enter your issue") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                viewModel.submitComplaint(issue)
                issue = ""
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            if (viewModel.isLoading) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White)
            } else {
                Text("Submit")
            }
        }

        if (viewModel.message.isNotEmpty()) {
            Text(viewModel.message, color = if (viewModel.message.contains("success")) Color(0xFF4CAF50) else Color.Red)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 📋 List
        when (state) {

            is ComplaintState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is ComplaintState.Success -> {

                LazyColumn {

                    items(state.list) { item ->

                        val color = when (item.status) {
                            "RESOLVED" -> Color(0xFF4CAF50)
                            else -> Color(0xFFFF9800)
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        ) {

                            Column(modifier = Modifier.padding(16.dp)) {

                                Text(item.issue, style = MaterialTheme.typography.titleMedium)

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    "Status: ${item.status}",
                                    color = color,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }

            is ComplaintState.Error -> {
                Text(state.message, color = Color.Red)
            }
        }
    }
}
