package com.example.civiq.ui.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.civiq.ui.components.*
import com.example.civiq.viewmodel.ChatViewModel

@Composable
fun ChatScreen(
    navController: NavController,
    viewModel: ChatViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val listState = rememberLazyListState()

    LaunchedEffect(state.messages.size, state.isTyping) {
        if (state.messages.isNotEmpty()) {
            listState.animateScrollToItem(
                state.messages.size + if (state.isTyping) 1 else 0
            )
        }
    }

    Scaffold(
        topBar = {
            AppHeader(navController, title = "Assistant")
        },
        bottomBar = {
            BottomNavBar(navController)
        },
        containerColor = AppColors.Slate100
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                item {
                    OfficialBanner(
                        message = "This is an automated system. Do not share sensitive personal information.",
                        icon = Icons.Outlined.Warning
                    )
                }

                if (state.messages.size <= 1) {
                    item {
                        QuickActionsGrid(viewModel::sendQuickAction)
                    }
                }

                items(state.messages) { msg ->
                    ChatMessageItem(
                        message = msg.text,
                        timestamp = msg.timestamp,
                        isUser = msg.isFromUser
                    )
                }

                if (state.isTyping) {
                    item { TypingIndicator() }
                }
            }

            ChatInputBar(
                input = state.input,
                onInputChange = viewModel::onInputChange,
                onSend = viewModel::sendMessage
            )
        }
    }
}

@Composable
private fun ChatInputBar(
    input: String,
    onInputChange: (String) -> Unit,
    onSend: () -> Unit
) {
    Surface(shadowElevation = 8.dp, color = Color.White) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = input,
                onValueChange = onInputChange,
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ask about services…") },
                shape = RoundedCornerShape(24.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { onSend() }),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppColors.Blue900,
                    unfocusedBorderColor = AppColors.Slate200
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = onSend,
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.Blue900)
            ) {
                Icon(Icons.Default.Send, null, tint = Color.White)
            }
        }
    }
}

@Composable
fun QuickActionsGrid(onActionClick: (String) -> Unit) {
    val actions = listOf(
        "Renew driver's license",
        "Apply for passport",
        "Pay property taxes",
        "Register to vote"
    )

    Column {
        Text(
            "SUGGESTED ACTIONS",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = AppColors.Slate500,
            modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
        )

        actions.chunked(2).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                row.forEach { action ->
                    SuggestionChip(
                        onClick = { onActionClick(action) },
                        label = { Text(action, fontSize = 12.sp) },
                        colors = SuggestionChipDefaults.suggestionChipColors(
                            containerColor = Color.White
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun TypingIndicator() {
    Surface(
        color = Color.White,
        shape = RoundedCornerShape(0.dp, 16.dp, 16.dp, 16.dp),
        shadowElevation = 1.dp
    ) {
        Text(
            "Typing…",
            modifier = Modifier.padding(16.dp),
            fontSize = 12.sp,
            color = AppColors.Slate500
        )
    }
}
