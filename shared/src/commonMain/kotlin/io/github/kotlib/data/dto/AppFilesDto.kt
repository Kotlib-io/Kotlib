package io.github.kotlib.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class AppFilesDto(
    val catalog: String,
    val discover: String
)
