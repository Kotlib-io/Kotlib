package io.github.kotlib.data.dto.catalog

import kotlinx.serialization.Serializable

@Serializable
data class CatalogResponseDto(
    val schemaVersion: Int,
    val categories: List<CategoryDto>,
    val libraries: List<LibraryDto>,
    val dataVersion: String
)
