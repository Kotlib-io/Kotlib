package io.github.kotlib.data.api

import io.github.kotlib.core.network.bodyOrThrow
import io.github.kotlib.data.dto.library.LibraryDetailDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class LibraryApi(private val client: HttpClient) {
    suspend fun getLibraryDetail(libraryName: String): LibraryDetailDto {
        try {
            return bodyOrThrow(client.get("libraries/$libraryName.json"))
        } catch (e: Exception) {
            throw Exception(e.message ?: "Server Error")
        }
    }
}
