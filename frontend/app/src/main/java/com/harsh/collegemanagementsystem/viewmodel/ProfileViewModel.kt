package com.harsh.collegemanagementsystem.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

data class Profile(
    val name: String,
    val registrationId: String,
    val course: String,
    val email: String
)

class ProfileViewModel : ViewModel() {

    var profile by mutableStateOf(
        Profile("Harsh", "R123", "B.Tech", "harsh@mail.com")
    )
}
