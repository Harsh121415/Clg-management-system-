package com.harsh.collegemanagementsystem.model

sealed class ResultState {

    object Loading : ResultState()

    data class Success(val list: List<ResultItem>) : ResultState()

    data class Error(val message: String) : ResultState()
}