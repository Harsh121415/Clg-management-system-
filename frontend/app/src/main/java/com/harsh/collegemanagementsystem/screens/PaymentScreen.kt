package com.harsh.collegemanagementsystem.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.harsh.collegemanagementsystem.model.PaymentState
import com.harsh.collegemanagementsystem.viewmodel.PaymentViewModel

@Composable
fun PaymentScreen(viewModel: PaymentViewModel = viewModel()) {

    val state = viewModel.state

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Fee Payment", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        when (state) {

            is PaymentState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            is PaymentState.Success -> {

                val data = state.data

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Column(modifier = Modifier.padding(16.dp)) {

                        Text("Amount: ₹${data.amount}")

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Status: ${data.status}")

                        Spacer(modifier = Modifier.height(16.dp))

                        if (data.status != "PAID") {
                            Button(onClick = {
                                viewModel.payNow()
                            }) {
                                Text("Pay Now")
                            }
                        }
                    }
                }

                if (viewModel.message.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(viewModel.message, color = if (viewModel.message.contains("Successful")) Color(0xFF4CAF50) else Color.Red)
                }
            }

            is PaymentState.Error -> {
                Text(state.message, color = Color.Red)
            }
        }
    }
}
