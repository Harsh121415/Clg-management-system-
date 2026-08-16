package com.harsh.collegemanagementsystem.model

sealed class AttendanceState {

    object Loading : AttendanceState()

    data class Success(val list: List<AttendanceItem>) : AttendanceState()

    data class Error(val message: String) : AttendanceState()
}