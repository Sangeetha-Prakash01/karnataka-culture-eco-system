package com.karunada.kala.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.POST

interface OpenRouterApi {

    @Headers(
        "Content-Type: application/json"
    )

    @POST("api/v1/chat/completions")

    suspend fun chat(

        @Header("Authorization")
        authorization: String,

        @Header("HTTP-Referer")
        referer: String = "https://karunadakala.app",

        @Header("X-Title")
        title: String = "Karunada Kala",

        @Body
        request: OpenRouterRequest

    ): Response<OpenRouterResponse>
}