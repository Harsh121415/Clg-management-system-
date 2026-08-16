package com.harsh.collegemanagementsystem.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harsh.collegemanagementsystem.model.ComplaintRequest
import com.harsh.collegemanagementsystem.model.ComplaintState
import com.harsh.collegemanagementsystem.network.RetrofitInstance
import kotlinx.coroutines.launch

class ComplaintViewModel(application: Application) : AndroidViewModel(application) {

    var state by mutableStateOf<ComplaintState>(ComplaintState.Loading)
    var message by mutableStateOf("")
    var isLoading by mutableStateOf(false)

    init {
        fetchComplaints()
    }

    fun fetchComplaints() {
        viewModelScope.launch {
            state = ComplaintState.Loading
            try {
                val api = RetrofitInstance.getApi(getApplication())
                val response = api.getComplaints()

                if (response.isSuccessful && response.body() != null) {
                    state = ComplaintState.Success(response.body()!!.complaints)
                } else {
                    state = ComplaintState.Error("Failed to fetch complaints")
                }
            } catch (e: Exception) {
                state = ComplaintState.Error(e.message ?: "Error occurred")
            }
        }
    }

    fun submitComplaint(issue: String) {
        if (issue.isBlank()) {
            message = "Please enter an issue"
            return
        }
        viewModelScope.launch {
            isLoading = true
            try {
                val api = RetrofitInstance.getApi(getApplication())
                val response = api.submitComplaint(ComplaintRequest(issue))

                if (response.isSuccessful) {
                    message = "Complaint submitted successfully"
                    fetchComplaints()
                } else {
                    message = "Submission failed"
                }
            } catch (e: Exception) {
                message = e.message ?: "Error"
            } finally {
                isLoading = false
            }
        }
    }
}
