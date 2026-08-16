package com.harsh.collegemanagementsystem.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class AiResponse(
    val performance: String,
    val suggestion: String,
    val risk: String
)

class AiViewModel : ViewModel() {
    var result by mutableStateOf<AiResponse?>(null)

    fun analyze(attendance: Int, marks: Int) {
        val performance: String
        val suggestion: String
        val risk: String

        if (attendance < 75 && marks < 45) {
            performance = "Poor"
            suggestion = "Attend classes regularly and focus on weak subjects"
            risk = "High Risk of Backlog"
        } else if (attendance < 75) {
            performance = "Average"
            suggestion = "Increase attendance to avoid detention"
            risk = "Medium Risk"
        } else if (marks < 50) {
            performance = "Average"
            suggestion = "Improve study strategy"
            risk = "Medium Risk"
        } else {
            performance = "Excellent"
            suggestion = "Keep it up!"
            risk = "Low Risk"
        }

        result = AiResponse(performance, suggestion, risk)
    }
}
