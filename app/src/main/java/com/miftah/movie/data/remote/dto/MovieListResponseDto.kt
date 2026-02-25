package com.miftah.movie.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Response from OMDB search endpoint: ?s=query&page=N
 * e.g. https://www.omdbapi.com/?apikey=KEY&s=batman&page=1
 */
@Serializable
data class OmdbSearchResponseDto(
    @SerialName("Search") val search: List<OmdbSearchItemDto>? = null,
    @SerialName("totalResults") val totalResults: String? = null,
    @SerialName("Response") val response: String,           // "True" | "False"
    @SerialName("Error") val error: String? = null,
)

/**
 * A single item in the OMDB search result list.
 * These don't include full plot/ratings — only summary fields.
 */
@Serializable
data class OmdbSearchItemDto(
    @SerialName("Title") val title: String,
    @SerialName("Year") val year: String,
    @SerialName("imdbID") val imdbId: String,
    @SerialName("Type") val type: String,       // "movie" | "series" | "episode"
    @SerialName("Poster") val poster: String,   // full URL or "N/A"
)
