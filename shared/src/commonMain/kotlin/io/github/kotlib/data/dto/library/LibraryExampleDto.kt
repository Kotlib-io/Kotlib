package io.github.kotlib.data.dto.library

import io.github.kotlib.data.dto.common.LocalizedTextDto
import kotlinx.serialization.Serializable

@Serializable
data class LibraryExampleDto(
    val id: String,
    val title: LocalizedTextDto,
    val language: String,
    val sourceSet: String,
    val testedVersion: String?,
    val targetVersion: String,
    val code: String,
    val requiredArtifactIds: List<String>
)
