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
import com.harsh.collegemanagementsystem.model.NoticeState
import com.harsh.collegemanagementsystem.viewmodel.NoticeViewModel

@Composable
fun NoticeScreen(viewModel: NoticeViewModel = viewModel()) {

    val state = viewModel.state

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Notices", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        when (state) {

            is NoticeState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is NoticeState.Success -> {

                LazyColumn {

                    items(state.list) { notice ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {

                            Column(modifier = Modifier.padding(16.dp)) {

                                Text(
                                    notice.title,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(notice.description)

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    notice.date,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }
            }

            is NoticeState.Error -> {
                Text(state.message, color = Color.Red)
            }
        }
    }
}
