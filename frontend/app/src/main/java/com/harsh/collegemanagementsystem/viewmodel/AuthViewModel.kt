package com.harsh.collegemanagementsystem.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harsh.collegemanagementsystem.datastore.TokenManager
import com.harsh.collegemanagementsystem.model.LoginRequest
import com.harsh.collegemanagementsystem.model.LoginResponse
import com.harsh.collegemanagementsystem.network.RetrofitInstance
import kotlinx.coroutines.launch

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val response: LoginResponse) : LoginState()
    data class Error(val message: String) : LoginState()
}

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val tokenManager = TokenManager(application)

    var loginState by mutableStateOf<LoginState>(LoginState.Idle)

    fun login(rid: String, password: String) {
        viewModelScope.launch {
            loginState = LoginState.Loading
            try {
                // Matching parameter 'pass' from LoginModels.kt
                val response = RetrofitInstance.api.login(
                    LoginRequest(rid, pass = password)
                )

                if (response.isSuccessful && response.body() != null) {
                    val data = response.body()!!

                    // 🔥 SAVE TOKEN
                    data.token?.let {
                        tokenManager.saveToken(it)
                    }

                    loginState = LoginState.Success(data)
                } else {
                    loginState = LoginState.Error("Invalid credentials")
                }
            } catch (e: Exception) {
                loginState = LoginState.Error(e.message ?: "Error")
            }
        }
    }
}
