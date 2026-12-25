package io.github.kotlib.data.dto.library

import io.github.kotlib.data.dto.common.LocalizedTextDto
import kotlinx.serialization.Serializable

@Serializable
data class LibraryAlternativeDto(
    val name: String,
    val url: String,
    val reason: LocalizedTextDto
)
