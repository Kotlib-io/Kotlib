package io.github.kotlib.data.dto.manifest

import kotlinx.serialization.Serializable

@Serializable
data class AppFilesDto(
    val catalog: String,
    val discover: String
)
