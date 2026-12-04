package com.example.pam_tugasmandiri.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun buatClient(): HttpClient = HttpClient {
    expectSuccess = true
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = false })
    }
    install(HttpTimeout) {
        requestTimeoutMillis = 15_000
    }
}

class LaporanApi(
    private val client: HttpClient = defaultClient,
    private val baseUrl: String = BASE_URL
) {
    suspend fun getSemua(): List<LaporanDto> =
        client.get("$baseUrl/posts").body()

    suspend fun getSatu(id: Int): LaporanDto =
        client.get("$baseUrl/posts/$id").body()

    suspend fun post(laporan: LaporanBaruDto): LaporanDto =
        client.post("$baseUrl/posts") {
            contentType(ContentType.Application.Json)
            setBody(laporan)
        }.body()

    companion object {
        const val BASE_URL = "https://jsonplaceholder.typicode.com"
        private val defaultClient = buatClient()
    }
}
