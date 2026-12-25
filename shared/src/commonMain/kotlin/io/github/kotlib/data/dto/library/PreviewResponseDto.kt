package io.github.kotlib.data.dto.library

import kotlinx.serialization.Serializable

@Serializable
data class PreviewResponseDto(
    val status: Int,
    val body: PreviewBodyDto
)
