package com.harsh.collegemanagementsystem.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harsh.collegemanagementsystem.model.ForgotPasswordRequest
import com.harsh.collegemanagementsystem.network.RetrofitInstance
import kotlinx.coroutines.launch

class ForgotPasswordViewModel(application: Application) : AndroidViewModel(application) {

    var message by mutableStateOf("")
    var isLoading by mutableStateOf(false)

    fun resetPassword(email: String) {
        if (email.isEmpty()) {
            message = "Please enter your email"
            return
        }

        viewModelScope.launch {
            isLoading = true
            try {
                val api = RetrofitInstance.getApi(getApplication())
                val response = api.forgotPassword(ForgotPasswordRequest(email))
                
                if (response.isSuccessful) {
                    message = "Reset link sent to your email"
                } else {
                    message = "Failed to send reset link"
                }
            } catch (e: Exception) {
                message = e.message ?: "An error occurred"
            } finally {
                isLoading = false
            }
        }
    }
}
