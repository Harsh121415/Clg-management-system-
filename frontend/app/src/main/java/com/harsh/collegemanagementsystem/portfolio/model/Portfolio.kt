package com.harsh.collegemanagementsystem.portfolio.model

data class Portfolio(
    val id:Long=0,
    val name:String="",
    val headline:String="",
    val course:String="",
    val semester: String = "",
    val cgpa: String = "",
    val aboutMe: String = ""
)