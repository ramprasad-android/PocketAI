package com.rramprasad.feature.chat.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rramprasad.core.model.ChatMessage
import com.rramprasad.core.model.MessageSender
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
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
class ChatViewModel @Inject constructor() : ViewModel() {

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
            delay(1000)
            val aiResponse = getSimulatedAiResponse(userPrompt)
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

    private fun getSimulatedAiResponse(prompt: String): String {
        return when {
            prompt.contains("quantum", ignoreCase = true) ->
                "Quantum computing leverages quantum mechanical phenomena like superposition and entanglement to perform computations exponentially faster for specific problems than classical computers!"
            prompt.contains("kotlin", ignoreCase = true) ->
                "Here is a Kotlin binary search implementation:\n\nfun <T : Comparable<T>> List<T>.binarySearch(element: T): Int {\n    var low = 0\n    var high = size - 1\n    while (low <= high) {\n        val mid = (low + high) ushr 1\n        val cmp = get(mid).compareTo(element)\n        if (cmp < 0) low = mid + 1\n        else if (cmp > 0) high = mid - 1\n        else return mid\n    }\n    return -1\n}"
            prompt.contains("productivity", ignoreCase = true) ->
                "Here are 5 tips to improve your productivity:\n\n1. Time-blocking your calendar\n2. The Pomodoro Technique (25m focus / 5m break)\n3. Prioritize with the Eisenhower Matrix\n4. Minimize context switching\n5. Review your goals daily"
            else ->
                "That's a great topic! As PocketAI, I am here to assist you with programming, writing, analysis, and problem-solving. How can I help you further with \"$prompt\"?"
        }
    }
}
