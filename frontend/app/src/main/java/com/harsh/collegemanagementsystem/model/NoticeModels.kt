package com.harsh.collegemanagementsystem.model

data class NoticeItem(
    val title: String,
    val description: String,
    val date: String
)

data class NoticeResponse(
    val notices: List<NoticeItem>
)