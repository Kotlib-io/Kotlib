package io.github.kotlib.data.dto.library

import kotlinx.serialization.Serializable

@Serializable
data class LibraryArtifactDto(
    val id: String,
    val name: String,
    val groupId: String,
    val artifactId: String,
    val alias: String,
    val sourceSets: List<String>,
    val platforms: List<String>,
    val repository: String,
    val configuration: String,
    val availableVersions: List<String>
)
