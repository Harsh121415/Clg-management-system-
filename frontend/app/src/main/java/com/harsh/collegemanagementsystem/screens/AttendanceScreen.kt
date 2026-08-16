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
import com.harsh.collegemanagementsystem.viewmodel.AttendanceState
import com.harsh.collegemanagementsystem.viewmodel.AttendanceViewModel

@Composable
fun AttendanceScreen(viewModel: AttendanceViewModel = viewModel()) {

    val state = viewModel.state

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Attendance", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        when (state) {

            is AttendanceState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is AttendanceState.Success -> {

                LazyColumn {

                    items(state.data) { item ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {

                                Text(item.subject)

                                Text("${item.percentage}%")
                            }
                        }
                    }
                }
            }

            is AttendanceState.Error -> {
                Text(state.message, color = Color.Red)
            }
        }
    }
}
