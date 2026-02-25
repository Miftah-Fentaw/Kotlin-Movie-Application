package com.miftah.movie.util

object Constants {
    const val OMDB_BASE_URL = "https://www.omdbapi.com/"

    // Curated search queries that act as "categories" since OMDB has no browse endpoints
    const val CATEGORY_POPULAR = "popular"
    const val CATEGORY_ACTION = "action"
    const val CATEGORY_COMEDY = "comedy"
    const val CATEGORY_DRAMA = "drama"
    const val CATEGORY_THRILLER = "thriller"

    // Map category key → default search query for OMDB
    val CATEGORY_QUERIES = mapOf(
        CATEGORY_POPULAR  to "marvel",
        CATEGORY_ACTION   to "action",
        CATEGORY_COMEDY   to "comedy",
        CATEGORY_DRAMA    to "drama",
        CATEGORY_THRILLER to "thriller",
    )

    fun categoryTitle(category: String): String = when (category) {
        CATEGORY_POPULAR  -> "⭐ Popular"
        CATEGORY_ACTION   -> "💥 Action"
        CATEGORY_COMEDY   -> "😂 Comedy"
        CATEGORY_DRAMA    -> "🎭 Drama"
        CATEGORY_THRILLER -> "😱 Thriller"
        else -> category.replaceFirstChar { it.uppercase() }
    }
}
