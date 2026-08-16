package com.harsh.collegemanagementsystem.model

data class AiResponseModels(
    val attendance: Int,
    val marks: Int,
    val prediction: Int,
    val score: Int,
    val suggestion: String,
    val weakSubjects: List<String>
)