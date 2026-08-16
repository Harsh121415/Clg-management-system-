package com.harsh.collegemanagementsystem.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harsh.collegemanagementsystem.model.NoticeState
import com.harsh.collegemanagementsystem.network.RetrofitInstance
import kotlinx.coroutines.launch

class NoticeViewModel(application: Application) : AndroidViewModel(application) {
    var state by mutableStateOf<NoticeState>(NoticeState.Loading)

    init {
        fetchNotices()
    }

    private fun fetchNotices() {
        viewModelScope.launch {
            try {
                // Using getApi(context) from RetrofitInstance
                val api = RetrofitInstance.getApi(getApplication())
                val response = api.getNotice()

                if (response.isSuccessful && response.body() != null) {
                    // NoticeState.Success expects 'list'
                    state = NoticeState.Success(response.body()!!.notices)
                } else {
                    state = NoticeState.Error("Failed to load notices")
                }
            } catch (e: Exception) {
                state = NoticeState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }
}
