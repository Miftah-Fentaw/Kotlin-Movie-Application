package com.miftah.movie.domain.model

/**
 * Full movie detail sourced from OMDB ?i=imdbID&plot=full response.
 *
 * OMDB differences vs TMDB:
 * - No trailers (YouTube/video links not provided)
 * - No numeric cast list (actors is a comma-separated string)
 * - Genres are a comma-separated string split into Genre objects
 * - Ratings come from multiple sources (IMDb, Rotten Tomatoes, Metacritic)
 * - All fields are nullable (OMDB returns "N/A" which we normalise to null)
 */
data class MovieDetail(
    val imdbId: String,
    val title: String,
    val year: String,
    val rated: String?,
    val released: String?,
    val runtime: String?,           // e.g. "148 min"
    val genres: List<Genre>,
    val director: String?,
    val writer: String?,
    val actors: List<String>,       // parsed from comma-separated "Actors" field
    val plot: String?,
    val language: String?,
    val country: String?,
    val awards: String?,
    val posterUrl: String?,
    val ratings: List<Rating>,      // IMDb, RT, Metacritic
    val metascore: String?,
    val imdbRating: String?,        // e.g. "8.3"
    val imdbVotes: String?,
    val type: String,
    val boxOffice: String?,
    val production: String?,
    val website: String?,
)

data class Genre(val name: String)

data class Rating(
    val source: String,   // "Internet Movie Database" | "Rotten Tomatoes" | "Metacritic"
    val value: String,    // "8.3/10" | "87%" | "74/100"
)
