package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

private const val LAPORAN_URL = "https://jsonplaceholder.typicode.com/posts"

@Serializable
data class LaporanDto(
    val id: Int = 0,
    val userId: Int,
    val title: String,
    val body: String
)

@Serializable
data class LaporanBaruDto(
    val userId: Int = 1,
    val title: String,
    val body: String
)

data class Laporan(
    val id: Int,
    val judul: String,
    val deskripsi: String,
    val pelaporId: Int
)

fun buatClient(): HttpClient = HttpClient {
    install(ContentNegotiation) {
        // DTO sesuai seluruh properti JSONPlaceholder /posts.
        json(Json { ignoreUnknownKeys = false })
    }
}

val client: HttpClient by lazy { buatClient() }

class LaporanApi(private val httpClient: HttpClient = client) {
    suspend fun getSemua(): List<LaporanDto> =
        httpClient.get(LAPORAN_URL).body()

    suspend fun getSatu(id: Int): LaporanDto =
        httpClient.get("$LAPORAN_URL/$id").body()

    suspend fun post(laporan: LaporanBaruDto): LaporanDto =
        httpClient.post(LAPORAN_URL) {
            contentType(ContentType.Application.Json)
            setBody(laporan)
        }.body()
}

fun LaporanDto.keLaporan(): Laporan = Laporan(
    id = id,
    judul = title,
    deskripsi = body,
    pelaporId = userId
)

@Composable
fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: DTO Laporan dan Ktor Client")
        Text("API JSONPlaceholder /posts: GET semua, GET satu, dan POST laporan.")
        Text("JSON strict aktif; LaporanDto mencocokkan field id, userId, title, dan body.")
    }
}
