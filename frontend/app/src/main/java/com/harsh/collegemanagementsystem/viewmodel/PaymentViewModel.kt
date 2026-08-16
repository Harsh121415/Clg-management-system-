package com.harsh.collegemanagementsystem.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harsh.collegemanagementsystem.model.PaymentState
import com.harsh.collegemanagementsystem.network.RetrofitInstance
import kotlinx.coroutines.launch

class PaymentViewModel(application: Application) : AndroidViewModel(application) {

    var state by mutableStateOf<PaymentState>(PaymentState.Loading)

    var message by mutableStateOf("")

    init {
        fetchPayment()
    }

    private fun fetchPayment() {
        viewModelScope.launch {
            try {
                // Using getApi(context) which is correctly defined in RetrofitInstance
                val api = RetrofitInstance.getApi(getApplication())
                val response = api.getPayment()

                if (response.isSuccessful && response.body() != null) {
                    state = PaymentState.Success(response.body()!!.payment)
                } else {
                    state = PaymentState.Error("Failed to fetch payment info")
                }
            } catch (e: Exception) {
                state = PaymentState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }

    fun payNow() {
        viewModelScope.launch {
            try {
                val api = RetrofitInstance.getApi(getApplication())
                val response = api.payFees()

                if (response.isSuccessful) {
                    message = "Payment Successful"
                    fetchPayment()
                } else {
                    message = "Payment Failed"
                }
            } catch (e: Exception) {
                message = e.message ?: "Payment Failed"
            }
        }
    }
}
