package io.github.kotlib.data.dto.library

import io.github.kotlib.data.dto.common.LocalizedTextDto
import kotlinx.serialization.Serializable

@Serializable
data class InstallationDto(
    val type: String,
    val repositories: List<String>,
    val defaultArtifactId: String,
    val defaultSourceSet: String,
    val versionAlias: String,
    val artifacts: List<LibraryArtifactDto>,
    val plugins: List<String>,
    val configurationSteps: List<LocalizedTextDto>
)
