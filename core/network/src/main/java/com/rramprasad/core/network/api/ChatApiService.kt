package com.rramprasad.core.network.api

import com.rramprasad.core.network.model.ChatCompletionRequest
import com.rramprasad.core.network.model.ChatCompletionResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ChatApiService {
    @POST("v1/chat/completions")
    suspend fun generateChatCompletion(
        @Body request: ChatCompletionRequest
    ): Response<ChatCompletionResponse>
}
