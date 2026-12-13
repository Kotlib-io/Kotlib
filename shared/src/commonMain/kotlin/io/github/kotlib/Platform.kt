package io.github.kotlib

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
