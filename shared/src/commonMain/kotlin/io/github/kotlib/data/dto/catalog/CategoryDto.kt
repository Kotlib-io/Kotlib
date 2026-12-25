package io.github.kotlib.data.dto.catalog

import io.github.kotlib.data.dto.common.LocalizedTextDto
import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto(
    val id: String,
    val name: LocalizedTextDto,
    val icon: String,
    val order: Int
)
