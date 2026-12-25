package io.github.kotlib.data.dto.catalog

import kotlinx.serialization.Serializable

@Serializable
data class LocalizedTextDto(
    val en: String,
    val fa: String
)
