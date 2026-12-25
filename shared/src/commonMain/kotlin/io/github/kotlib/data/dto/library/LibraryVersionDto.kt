package io.github.kotlib.data.dto.library

import io.github.kotlib.data.dto.common.LocalizedTextDto
import kotlinx.serialization.Serializable

@Serializable
data class LibraryVersionDto(
    val version: String,
    val channel: String,
    val releasedAt: String?,
    val releaseNotes: LocalizedTextDto,
    val releaseUrl: String
)
