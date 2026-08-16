package com.harsh.collegemanagementsystem.model

data class ResultItem(
    val subject: String,
    val marks: Int,
    val maxMarks: Int
)

data class ResultResponse(
    val results: List<ResultItem>
)