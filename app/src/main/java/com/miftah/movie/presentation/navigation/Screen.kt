package com.miftah.movie.presentation.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Search : Screen("search")
    data object MovieDetail : Screen("movie_detail/{imdbId}") {
        fun createRoute(imdbId: String) = "movie_detail/$imdbId"
    }
    data object MovieList : Screen("movie_list/{category}") {
        fun createRoute(category: String) = "movie_list/$category"
    }
}
