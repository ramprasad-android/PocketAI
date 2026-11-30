package com.rramprasad.core.domain

interface ChatRepository {
    suspend fun generateAiResponse(prompt: String): String
}
