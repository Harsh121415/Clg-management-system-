package com.harsh.collegemanagementsystem.model

data class LoginRequest(
    val rid: String,
    val pass: String
)

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val token: String? = null
)
