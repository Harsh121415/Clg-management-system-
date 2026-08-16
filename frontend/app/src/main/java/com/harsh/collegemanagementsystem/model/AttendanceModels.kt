package com.harsh.collegemanagementsystem.model

data class AttendanceItem(
    val subject: String,
    val percentage: Int
)

data class AttendanceResponse(
    val attendance: List<AttendanceItem>
)