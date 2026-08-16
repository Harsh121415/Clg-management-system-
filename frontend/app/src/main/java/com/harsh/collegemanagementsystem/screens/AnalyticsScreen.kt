package com.harsh.collegemanagementsystem.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.harsh.collegemanagementsystem.viewmodel.MainViewModel

@Composable
fun AnalyticsScreen(viewModel: MainViewModel = viewModel()) {

    val marks = viewModel.marksList

    LaunchedEffect(Unit) {
        viewModel.loadResults()
    }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Academic Analytics", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        if (marks.isEmpty()) {
            CircularProgressIndicator()
        } else {
            LazyColumn {
                items(marks) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(item.subject)
                            Text("${item.marks}/${item.maxMarks}")
                        }
                    }
                }
            }
        }
    }
}
