package com.harsh.collegemanagementsystem.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harsh.collegemanagementsystem.model.AttendanceItem
import com.harsh.collegemanagementsystem.network.RetrofitInstance
import kotlinx.coroutines.launch

sealed class AttendanceState {
    object Loading : AttendanceState()
    data class Success(val data: List<AttendanceItem>) : AttendanceState()
    data class Error(val message: String) : AttendanceState()
}

class AttendanceViewModel(application: Application) : AndroidViewModel(application) {
    var state by mutableStateOf<AttendanceState>(AttendanceState.Loading)

    init {
        fetchAttendance()
    }

    private fun fetchAttendance() {
        viewModelScope.launch {
            try {
                // Using getApi(context) from RetrofitInstance
                val api = RetrofitInstance.getApi(getApplication())
                val response = api.getAttendance()

                if (response.isSuccessful && response.body() != null) {
                    state = AttendanceState.Success(response.body()!!.attendance)
                } else {
                    state = AttendanceState.Error("Failed to load attendance data")
                }
            } catch (e: Exception) {
                state = AttendanceState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }
}
