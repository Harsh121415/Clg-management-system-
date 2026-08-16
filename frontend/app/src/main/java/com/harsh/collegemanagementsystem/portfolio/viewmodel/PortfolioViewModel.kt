package com.harsh.collegemanagementsystem.portfolio.viewmodel

import androidx.lifecycle.ViewModel
import com.harsh.collegemanagementsystem.portfolio.model.*
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class PortfolioViewModel : ViewModel() {
    private val _portfolio = MutableStateFlow(
        Portfolio(
            name = "Harsh Raj",
            headline = "Android Developer",
            course = "B.Tech(CSE)",
            semester = "Semester 7",
            cgpa = "8.2",
            aboutMe = "Passionate Android Developer with Spring Boot knowledge."
        )
    )
    val portfolio: StateFlow<Portfolio> = _portfolio.asStateFlow()

    private val _skills = MutableStateFlow(
        listOf(
            Skill(name = "Kotlin"),
            Skill(name = "Java"),
            Skill(name = "Spring Boot"),
            Skill(name = "Android Studio")
        )
    )
    val skills: StateFlow<List<Skill>> = _skills.asStateFlow()

    private val _projects = MutableStateFlow(
        listOf(
            Project(
                title = "College Management System",
                description = "Android + Spring Boot Application",
                technologies = "Kotlin, MySQL",
                githubLink = ""
            )
        )
    )
    val projects: StateFlow<List<Project>> = _projects.asStateFlow()

    private val _certifications = MutableStateFlow(
        listOf(
            Certification(
                title = "Android Development",
                organization = "Google",
                year = "2025"
            ),
            Certification(
                title = "Java Programming",
                organization = "IBM",
                year = "2024"
            )
        )
    )
    val certifications: StateFlow<List<Certification>> = _certifications.asStateFlow()

    private val _achievements = MutableStateFlow(
        listOf(
            Achievement(
                title = "Hackathon Winner",
                description = "1st Position"
            ),
            Achievement(
                title = "Coding Competition",
                description = "Runner Up"
            )
        )
    )
    val achievements: StateFlow<List<Achievement>> = _achievements.asStateFlow()
}
