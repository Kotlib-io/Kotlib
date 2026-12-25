package io.github.kotlib.data.dto.common

import kotlinx.serialization.Serializable

@Serializable
data class LocalizedTextDto(
    val en: String,
    val fa: String
)
