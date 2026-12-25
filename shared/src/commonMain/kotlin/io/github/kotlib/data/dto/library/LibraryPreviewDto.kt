package io.github.kotlib.data.dto.library

import io.github.kotlib.data.dto.common.LocalizedTextDto
import kotlinx.serialization.Serializable

@Serializable
data class LibraryPreviewDto(
    val id: String,
    val type: String,
    val title: LocalizedTextDto,
    val request: PreviewRequestDto,
    val response: PreviewResponseDto
)
