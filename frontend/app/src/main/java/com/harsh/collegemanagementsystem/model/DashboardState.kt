package com.harsh.collegemanagementsystem.model

sealed class DashboardState {

    object Loading : DashboardState()

    data class Success(val data: DashboardResponse) : DashboardState()

    data class Error(val message: String) : DashboardState()
}