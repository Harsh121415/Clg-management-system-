package com.harsh.collegemanagementsystem.model

data class ForgotPasswordRequest(
    val email: String
)

data class ForgotPasswordResponse(
    val message: String
)
