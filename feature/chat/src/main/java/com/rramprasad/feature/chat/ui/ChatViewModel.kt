package com.rramprasad.feature.chat.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rramprasad.core.domain.ChatRepository
import com.rramprasad.core.model.ChatMessage
import com.rramprasad.core.model.MessageSender
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val inputText: String = "",
    val isGenerating: Boolean = false,
    val suggestions: List<String> = listOf(
        "Explain quantum computing in simple terms",
        "Write a Kotlin function for binary search",
        "Give me 5 tips to improve productivity",
        "Help me brainstorm features for an AI app"
    )
)

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    fun onInputTextChanged(text: String) {
        _uiState.update { it.copy(inputText = text) }
    }

    fun sendMessage(text: String = _uiState.value.inputText) {
        val trimmed = text.trim()
        if (trimmed.isEmpty() || _uiState.value.isGenerating) return

        val userMessage = ChatMessage(
            content = trimmed,
            sender = MessageSender.USER
        )

        _uiState.update { currentState ->
            currentState.copy(
                messages = currentState.messages + userMessage,
                inputText = "",
                isGenerating = true
            )
        }

        generateAiResponse(trimmed)
    }

    fun selectSuggestion(suggestion: String) {
        onInputTextChanged(suggestion)
    }

    fun clearChat() {
        _uiState.update { it.copy(messages = emptyList(), isGenerating = false) }
    }

    private fun generateAiResponse(userPrompt: String) {
        viewModelScope.launch {
            val aiResponse = chatRepository.generateAiResponse(userPrompt)
            val aiMessage = ChatMessage(
                content = aiResponse,
                sender = MessageSender.ASSISTANT
            )
            _uiState.update { currentState ->
                currentState.copy(
                    messages = currentState.messages + aiMessage,
                    isGenerating = false
                )
            }
        }
    }
}
