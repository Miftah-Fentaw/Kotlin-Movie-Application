package com.miftah.movie.domain.model

/**
 * Lightweight movie representation used in list/search results.
 * Sourced from OMDB ?s= search response (limited fields).
 */
data class Movie(
    val imdbId: String,     // e.g. "tt0232500"
    val title: String,
    val year: String,       // e.g. "2001" or "2001–2003" for series
    val posterUrl: String?, // direct image URL (or null if N/A)
    val type: String,       // "movie" | "series" | "episode"
)
