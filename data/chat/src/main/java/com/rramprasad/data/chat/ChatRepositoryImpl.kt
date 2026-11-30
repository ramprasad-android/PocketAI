package com.rramprasad.data.chat

import com.rramprasad.core.domain.ChatRepository
import com.rramprasad.core.network.api.ChatApiService
import com.rramprasad.core.network.model.ChatCompletionRequest
import com.rramprasad.core.network.model.NetworkChatMessage
import javax.inject.Inject

class ChatRepositoryImpl @Inject constructor(
    private val chatApiService: ChatApiService
) : ChatRepository {

    override suspend fun generateAiResponse(prompt: String): String {
        return try {
            val request = ChatCompletionRequest(
                messages = listOf(
                    NetworkChatMessage(role = "user", content = prompt)
                )
            )
            val response = chatApiService.generateChatCompletion(request)
            if (response.isSuccessful) {
                response.body()?.choices?.firstOrNull()?.message?.content
                    ?: "No response content received from server."
            } else {
                "Error ${response.code()}: ${response.errorBody()?.string() ?: "Failed to get response"}"
            }
        } catch (e: Exception) {
            "Network error: ${e.localizedMessage ?: "Unable to connect to server"}"
        }
    }
}
