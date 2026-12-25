package io.github.kotlib.data.dto.library

import kotlinx.serialization.Serializable

@Serializable
data class PreviewRequestDto(
    val method: String,
    val path: String
)
