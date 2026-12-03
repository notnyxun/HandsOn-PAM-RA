package com.itera.pam.p10.ai

import com.itera.pam.p10.URL_GEMINI
import com.itera.pam.p10.geminiApiKey
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.Json

fun buatGeminiHttpClient(): HttpClient = HttpClient {
    expectSuccess = true
    install(HttpTimeout) {
        requestTimeoutMillis = 15_000
        connectTimeoutMillis = 10_000
    }
    install(ContentNegotiation) {
        json(Json { ignoreUnknownKeys = true })
    }
}

class AsistenGemini(
    private val client: HttpClient = buatGeminiHttpClient(),
    private val kunci: String = geminiApiKey()
) : AsistenLaporan {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        if (kunci.isBlank()) {
            return Result.failure(IllegalStateException("GEMINI_API_KEY belum diisi di local.properties"))
        }

        return try {
            val jawab: GeminiResponse = client.post(URL_GEMINI) {
                parameter("key", kunci)
                contentType(ContentType.Application.Json)
                setBody(permintaan(susunPrompt(isi)))
            }.body()

            val teks = jawab.candidates
                ?.firstOrNull()
                ?.content
                ?.parts
                ?.firstOrNull()
                ?.text
                ?.takeIf { it.isNotBlank() }
                ?: return Result.failure(IllegalStateException("Gemini tidak memberi jawaban"))

            Result.success(json.decodeFromString<SaranLaporan>(teks))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
