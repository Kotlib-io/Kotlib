package io.github.kotlib.data.api

import io.github.kotlib.core.network.bodyOrThrow
import io.github.kotlib.data.dto.manifest.AppConfigDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get

class ManifestApi(private val client: HttpClient) {
    suspend fun getManifest(): AppConfigDto {
        try {
            return bodyOrThrow(client.get("manifest.json"))
        } catch (e: Exception) {
            throw Exception(e.message ?: "Server Error")
        }
    }
}
