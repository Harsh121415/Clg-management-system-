package com.harsh.collegemanagementsystem.model
data class ComplaintItem(
    val id: Int,
    val issue: String,
    val status: String
)

data class ComplaintResponse(
    val complaints: List<ComplaintItem>
)

data class ComplaintRequest(
    val issue: String
)