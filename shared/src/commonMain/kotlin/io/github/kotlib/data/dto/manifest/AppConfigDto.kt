package io.github.kotlib.data.dto.manifest

import kotlinx.serialization.Serializable

@Serializable
data class AppConfigDto(
    val schemaVersion: Int,
    val dataVersion: String,
    val updatedAt: String,
    val libraryCount: Int,
    val files: AppFilesDto,
    val supportedLanguages: List<String>,
    val defaultLanguage: String,
    val appVersion: String,
    val appVersionCode: Int,
    val appUpdateUrl: String
)
