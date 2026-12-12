package com.mmdpuff.kotlib

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
