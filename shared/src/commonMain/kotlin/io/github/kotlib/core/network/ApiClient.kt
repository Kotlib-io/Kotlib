package io.github.kotlib.core.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.http.encodedPath
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

fun initialization() = HttpClient {
    defaultRequest {
        url {
            protocol = URLProtocol.HTTPS
            host = "kotlib-io.github.io"
            encodedPath = "/kotlib-data/api/v1/"
        }
        contentType(ContentType.Application.Json)
    }
    install(Logging) {
        logger = Logger.DEFAULT
    }
    install(ContentNegotiation) {
        json(
            Json {
                ignoreUnknownKeys = true
            }
        )
    }
}
