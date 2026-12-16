package io.github.kotlib.core.network

import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess

suspend inline fun <reified T> bodyOrThrow(response: HttpResponse): T {
    if (!response.status.isSuccess()) {
        throw Exception(response.bodyAsText())
    }
    return try {
        response.body<T>()
    } catch (e: Exception) {
        throw Exception("Failed to parse response: ${e.message}", e)
    }
}
