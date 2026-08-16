package com.harsh.collegemanagementsystem.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harsh.collegemanagementsystem.model.DashboardResponse
import com.harsh.collegemanagementsystem.network.RetrofitInstance
import kotlinx.coroutines.launch

sealed class DashboardState {
    object Loading : DashboardState()
    data class Success(val data: DashboardResponse) : DashboardState()
    data class Error(val message: String) : DashboardState()
}

class DashboardViewModel(application: Application) : AndroidViewModel(application) {

    var state by mutableStateOf<DashboardState>(DashboardState.Loading)

    init {
        fetchDashboard()
    }

    private fun fetchDashboard() {
        viewModelScope.launch {
            try {
                // Using getApi(context) which is correctly defined in RetrofitInstance
                val response = RetrofitInstance.getApi(getApplication()).getDashboard()

                if (response.isSuccessful && response.body() != null) {
                    state = DashboardState.Success(response.body()!!)
                } else {
                    state = DashboardState.Error("Failed to load dashboard data")
                }
            } catch (e: Exception) {
                state = DashboardState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }
}
