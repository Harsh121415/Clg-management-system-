package com.harsh.collegemanagementsystem.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TeacherScreen() {

    var student by remember { mutableStateOf("") }
    var present by remember { mutableStateOf(true) }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Mark Attendance", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = student,
            onValueChange = { student = it },
            label = { Text("Student ID") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Checkbox(checked = present, onCheckedChange = { present = it })
            Text("Present")
        }

        Button(
            onClick = { /* API later */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }
    }
}
