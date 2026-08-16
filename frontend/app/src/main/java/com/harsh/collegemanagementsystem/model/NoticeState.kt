package com.harsh.collegemanagementsystem.model

sealed class NoticeState {

    object Loading : NoticeState()

    data class Success(val list: List<NoticeItem>) : NoticeState()

    data class Error(val message: String) : NoticeState()
}