package io.github.kotlib.data.api

import io.github.kotlib.core.network.bodyOrThrow
import io.github.kotlib.data.dto.catalog.CatalogResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class CatalogApi(private val client: HttpClient) {
    suspend fun getCatalog(): CatalogResponseDto {
        try {
            return bodyOrThrow(client.get("catalog.json"))
        } catch (e: Exception) {
            throw Exception(e.message ?: "Server Error")
        }
    }
}
