package com.harsh.collegemanagementsystem.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harsh.collegemanagementsystem.model.AiResponse
import com.harsh.collegemanagementsystem.model.ChatMessage
import com.harsh.collegemanagementsystem.model.ResultItem
import com.harsh.collegemanagementsystem.network.RetrofitInstance
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val api = RetrofitInstance.getApi(application)

    var aiData by mutableStateOf<AiResponse?>(null)
    var marksList by mutableStateOf<List<ResultItem>>(emptyList())
    val chatMessages = mutableStateListOf<ChatMessage>()

    fun loadAi() {
        viewModelScope.launch {
            try {
                val res = api.getAiAnalysis()
                if (res.isSuccessful) {
                    aiData = res.body()
                }
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun loadResults() {
        viewModelScope.launch {
            try {
                val res = api.getResult()
                if (res.isSuccessful) {
                    marksList = res.body()?.results ?: emptyList()
                }
            } catch (e: Exception) {
                // Handle error
            }
        }
    }

    fun sendMessage(message: String) {
        chatMessages.add(ChatMessage(message, true))
        viewModelScope.launch {
            try {
                val response = api.chat(mapOf("message" to message))
                if (response.isSuccessful) {
                    val reply = response.body()?.get("reply") ?: "No response"
                    chatMessages.add(ChatMessage(reply, false))
                }
            } catch (e: Exception) {
                chatMessages.add(ChatMessage("Error: ${e.message}", false))
            }
        }
    }
}
