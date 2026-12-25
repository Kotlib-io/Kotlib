package io.github.kotlib.data.dto.library

import kotlinx.serialization.Serializable

@Serializable
data class PreviewBodyDto(
    val name: String,
    val multiplatform: Boolean
)
