package com.harsh.collegemanagementsystem.model

sealed class ComplaintState {
    object Loading : ComplaintState()
    data class Success(val list: List<ComplaintItem>) : ComplaintState()
    data class Error(val message: String) : ComplaintState()
}
