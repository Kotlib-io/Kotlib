package io.github.kotlib.data.dto.library

import kotlinx.serialization.Serializable

@Serializable
data class LibraryLinksDto(
    val github: String,
    val documentation: String,
    val website: String,
    val releases: String
)
