package io.github.kotlib.data.dto.catalog

import io.github.kotlib.data.dto.common.LocalizedTextDto
import kotlinx.serialization.Serializable

@Serializable
data class LibraryDto(
    val id: String,
    val name: String,
    val publisher: String,
    val iconUrl: String?,
    val summary: LocalizedTextDto,
    val categoryIds: List<String>,
    val tags: List<String>,
    val platforms: List<String>,
    val license: String,
    val repositoryUrl: String,
    val latestStableVersion: String,
    val stars: Int?,
    val isOfficial: Boolean,
    val isDeprecated: Boolean,
    val searchKeywords: List<String>,
    val updatedAt: String?,
    val metadataUpdatedAt: String?,
    val detailRevision: String,
    val detailPath: String
)
