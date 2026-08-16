package com.harsh.collegemanagementsystem.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harsh.collegemanagementsystem.model.ResultItem
import com.harsh.collegemanagementsystem.network.RetrofitInstance
import kotlinx.coroutines.launch

sealed class ResultState {
    object Loading : ResultState()
    data class Success(val results: List<ResultItem>) : ResultState()
    data class Error(val message: String) : ResultState()
}

class ResultViewModel(application: Application) : AndroidViewModel(application) {

    var state by mutableStateOf<ResultState>(ResultState.Loading)

    init {
        fetchResult()
    }

    private fun fetchResult() {
        viewModelScope.launch {
            try {
                // Using getApi(context) from RetrofitInstance
                val api = RetrofitInstance.getApi(getApplication())
                val response = api.getResult()

                if (response.isSuccessful && response.body() != null) {
                    state = ResultState.Success(response.body()!!.results)
                } else {
                    state = ResultState.Error("Failed to fetch results")
                }
            } catch (e: Exception) {
                state = ResultState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }
}
