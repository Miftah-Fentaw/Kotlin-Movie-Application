package com.miftah.movie.data.mapper

import com.miftah.movie.data.remote.dto.OmdbDetailDto
import com.miftah.movie.data.remote.dto.OmdbRatingDto
import com.miftah.movie.data.remote.dto.OmdbSearchItemDto
import com.miftah.movie.domain.model.Genre
import com.miftah.movie.domain.model.Movie
import com.miftah.movie.domain.model.MovieDetail
import com.miftah.movie.domain.model.Rating

// ── OMDB Search item → Movie (list card) ─────────────────────────────────

fun OmdbSearchItemDto.toDomain(): Movie = Movie(
    imdbId = imdbId,
    title = title,
    year = year,
    posterUrl = poster.takeIf { it != "N/A" },
    type = type,
)

// ── OMDB Detail → MovieDetail ─────────────────────────────────────────────

fun OmdbDetailDto.toDomain(): MovieDetail = MovieDetail(
    imdbId = imdbId,
    title = title,
    year = year,
    rated = rated.takeIf { it != "N/A" },
    released = released.takeIf { it != "N/A" },
    runtime = runtime.takeIf { it != "N/A" },
    genres = genre.splitComma().map { Genre(name = it) },
    director = director.takeIf { it != "N/A" },
    writer = writer.takeIf { it != "N/A" },
    actors = actors.splitComma(),
    plot = plot.takeIf { it != "N/A" },
    language = language.takeIf { it != "N/A" },
    country = country.takeIf { it != "N/A" },
    awards = awards.takeIf { it != "N/A" },
    posterUrl = poster.takeIf { it != "N/A" },
    ratings = ratings.map { it.toDomain() },
    metascore = metascore.takeIf { it != "N/A" },
    imdbRating = imdbRating.takeIf { it != "N/A" },
    imdbVotes = imdbVotes.takeIf { it != "N/A" },
    type = type,
    boxOffice = boxOffice?.takeIf { it != "N/A" },
    production = production?.takeIf { it != "N/A" },
    website = website?.takeIf { it != "N/A" },
)

fun OmdbRatingDto.toDomain(): Rating = Rating(source = source, value = value)

// ── Helpers ───────────────────────────────────────────────────────────────

private fun String.splitComma(): List<String> =
    split(",").map { it.trim() }.filter { it.isNotEmpty() && it != "N/A" }
