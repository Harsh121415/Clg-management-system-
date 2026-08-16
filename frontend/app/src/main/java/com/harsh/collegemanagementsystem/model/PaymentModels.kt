package com.harsh.collegemanagementsystem.model

data class PaymentInfo(
    val amount: Double,
    val status: String
)

data class PaymentResponse(
    val payment: PaymentInfo
)