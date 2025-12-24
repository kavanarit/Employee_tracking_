package com.example.sush.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

data class ChatGroup(val name: String, val description: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupMessageScreen(chatGroup: ChatGroup) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(chatGroup.name) })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Text("Group Message Screen")
        }
    }
}