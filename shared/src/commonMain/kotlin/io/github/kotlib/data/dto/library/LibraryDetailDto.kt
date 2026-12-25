package io.github.kotlib.data.dto.library

import io.github.kotlib.data.dto.common.LocalizedTextDto
import kotlinx.serialization.Serializable

@Serializable
data class LibraryDetailDto(
    val schemaVersion: Int,
    val id: String,
    val name: String,
    val publisher: String,
    val overview: LocalizedTextDto,
    val description: LocalizedTextDto,
    val features: List<LocalizedTextDto>,
    val links: LibraryLinksDto,
    val installation: InstallationDto,
    val versions: List<LibraryVersionDto>,
    val examples: List<LibraryExampleDto>,
    val previews: List<LibraryPreviewDto>,
    val alternatives: List<LibraryAlternativeDto>,
    val revision: String
)
