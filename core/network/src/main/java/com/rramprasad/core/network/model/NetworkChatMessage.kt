package com.rramprasad.core.network.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NetworkChatMessage(
    @SerialName("role") val role: String,
    @SerialName("content") val content: String
)

@Serializable
data class ChatCompletionRequest(
    @SerialName("model") val model: String = "gpt-3.5-turbo",
    @SerialName("messages") val messages: List<NetworkChatMessage>,
    @SerialName("temperature") val temperature: Double = 0.7
)

@Serializable
data class ChatCompletionResponse(
    @SerialName("id") val id: String? = null,
    @SerialName("choices") val choices: List<ChatChoice> = emptyList()
)

@Serializable
data class ChatChoice(
    @SerialName("index") val index: Int = 0,
    @SerialName("message") val message: NetworkChatMessage
)
