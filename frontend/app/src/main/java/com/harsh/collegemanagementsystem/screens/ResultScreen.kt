package com.harsh.collegemanagementsystem.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.harsh.collegemanagementsystem.viewmodel.ResultState
import com.harsh.collegemanagementsystem.viewmodel.ResultViewModel

@Composable
fun ResultScreen(viewModel: ResultViewModel = viewModel()) {

    val state = viewModel.state

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Results", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        when (state) {

            is ResultState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is ResultState.Success -> {

                LazyColumn {

                    items(state.results) { item ->

                        val percentage = (item.marks * 100) / item.maxMarks

                        val color = if (percentage < 40) Color.Red else Color(0xFF4CAF50)

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {

                            Column(modifier = Modifier.padding(16.dp)) {

                                Text(item.subject, style = MaterialTheme.typography.titleMedium)

                                Text("Marks: ${item.marks}/${item.maxMarks}")

                                Text(
                                    "Percentage: $percentage%",
                                    color = color,
                                    fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            is ResultState.Error -> {
                Text(state.message, color = Color.Red)
            }
        }
    }
}
