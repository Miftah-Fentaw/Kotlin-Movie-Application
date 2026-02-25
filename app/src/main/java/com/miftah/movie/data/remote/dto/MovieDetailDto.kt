package com.miftah.movie.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Full detail response from OMDB: ?i=imdbID&plot=full
 * e.g. https://www.omdbapi.com/?apikey=KEY&i=tt0232500&plot=full
 *
 * Note: OMDB does NOT provide trailers, cast lists, or similar movies.
 * Ratings are an array from different sources (IMDb, Rotten Tomatoes, Metacritic).
 */
@Serializable
data class OmdbDetailDto(
    @SerialName("Title") val title: String,
    @SerialName("Year") val year: String,
    @SerialName("Rated") val rated: String = "N/A",
    @SerialName("Released") val released: String = "N/A",
    @SerialName("Runtime") val runtime: String = "N/A",
    @SerialName("Genre") val genre: String = "N/A",         // comma-separated string
    @SerialName("Director") val director: String = "N/A",
    @SerialName("Writer") val writer: String = "N/A",
    @SerialName("Actors") val actors: String = "N/A",       // comma-separated
    @SerialName("Plot") val plot: String = "N/A",
    @SerialName("Language") val language: String = "N/A",
    @SerialName("Country") val country: String = "N/A",
    @SerialName("Awards") val awards: String = "N/A",
    @SerialName("Poster") val poster: String = "N/A",       // full URL or "N/A"
    @SerialName("Ratings") val ratings: List<OmdbRatingDto> = emptyList(),
    @SerialName("Metascore") val metascore: String = "N/A",
    @SerialName("imdbRating") val imdbRating: String = "N/A",
    @SerialName("imdbVotes") val imdbVotes: String = "N/A",
    @SerialName("imdbID") val imdbId: String,
    @SerialName("Type") val type: String = "movie",
    @SerialName("DVD") val dvd: String? = null,
    @SerialName("BoxOffice") val boxOffice: String? = null,
    @SerialName("Production") val production: String? = null,
    @SerialName("Website") val website: String? = null,
    @SerialName("Response") val response: String,
    @SerialName("Error") val error: String? = null,
)

@Serializable
data class OmdbRatingDto(
    @SerialName("Source") val source: String,
    @SerialName("Value") val value: String,
)
