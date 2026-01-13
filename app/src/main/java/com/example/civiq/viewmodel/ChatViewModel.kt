package com.example.civiq.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.civiq.data.model.ChatMessage
import com.example.civiq.data.model.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ChatUiState(
    val messages: List<ChatMessage> = listOf(
        ChatMessage(
            text = "Hello! I'm your CIVIQ AI Assistant. I can help you find services, check eligibility, and answer questions.\n\nWhat can I help you with today?",
            isFromUser = false
        )
    ),
    val input: String = "",
    val isTyping: Boolean = false
)

class ChatViewModel : ViewModel() {

    private val repository = ChatRepository()
    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    fun onInputChange(newValue: String) {
        _uiState.value = _uiState.value.copy(input = newValue)
    }

    fun sendMessage() {
        val currentInput = _uiState.value.input
        if (currentInput.isBlank()) return

        // 1. Add User Message
        val userMsg = ChatMessage(text = currentInput, isFromUser = true)
        _uiState.value = _uiState.value.copy(
            messages = _uiState.value.messages + userMsg,
            input = "",
            isTyping = true
        )

        // 2. Fetch AI Response
        viewModelScope.launch {
            val responseText = repository.generateResponse(currentInput)
            val aiMsg = ChatMessage(text = responseText, isFromUser = false)

            _uiState.value = _uiState.value.copy(
                messages = _uiState.value.messages + aiMsg,
                isTyping = false
            )
        }
    }

    fun sendQuickAction(action: String) {
        onInputChange(action)
        sendMessage()
    }
}