package com.harsh.collegemanagementsystem.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.harsh.collegemanagementsystem.model.ChatMessage
import com.harsh.collegemanagementsystem.viewmodel.MainViewModel

@Composable
fun ChatScreen(viewModel: MainViewModel = viewModel()) {

    var message by remember { mutableStateOf("") }
    val chats = viewModel.chatMessages

    Column(modifier = Modifier.fillMaxSize()) {

        LazyColumn(
            modifier = Modifier.weight(1f).padding(8.dp),
            reverseLayout = false
        ) {
            items(chats) {
                ChatBubble(it)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ask AI...") }
            )

            Button(
                onClick = {
                    if (message.isNotBlank()) {
                        viewModel.sendMessage(message)
                        message = ""
                    }
                },
                modifier = Modifier.height(56.dp)
            ) {
                Text("Send")
            }
        }
    }
}

@Composable
fun ChatBubble(chat: ChatMessage) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement =
            if (chat.isUser) Arrangement.End else Arrangement.Start
    ) {

        Box(
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .background(
                    if (chat.isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                    RoundedCornerShape(
                        topStart = 12.dp,
                        topEnd = 12.dp,
                        bottomStart = if (chat.isUser) 12.dp else 0.dp,
                        bottomEnd = if (chat.isUser) 0.dp else 12.dp
                    )
                )
                .padding(12.dp)
        ) {
            Text(
                text = chat.message,
                color = if (chat.isUser) Color.White else MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
    }
}
