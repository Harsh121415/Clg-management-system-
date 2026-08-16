package com.harsh.collegemanagementsystem.model

sealed class PaymentState {

    object Loading : PaymentState()

    data class Success(val data: PaymentInfo) : PaymentState()

    data class Error(val message: String) : PaymentState()
}