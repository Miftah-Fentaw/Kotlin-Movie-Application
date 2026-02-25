package com.miftah.movie.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.miftah.movie.presentation.home.HomeScreen
import com.miftah.movie.presentation.moviedetail.MovieDetailScreen
import com.miftah.movie.presentation.movielist.MovieListScreen
import com.miftah.movie.presentation.search.SearchScreen

@Composable
fun MovieNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onMovieClick = { imdbId ->
                    navController.navigate(Screen.MovieDetail.createRoute(imdbId))
                },
                onSeeAllClick = { category ->
                    navController.navigate(Screen.MovieList.createRoute(category))
                }
            )
        }

        composable(Screen.Search.route) {
            SearchScreen(
                onMovieClick = { imdbId ->
                    navController.navigate(Screen.MovieDetail.createRoute(imdbId))
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.MovieDetail.route,
            arguments = listOf(navArgument("imdbId") { type = NavType.StringType })
        ) { backStackEntry ->
            val imdbId = backStackEntry.arguments?.getString("imdbId") ?: return@composable
            MovieDetailScreen(
                imdbId = imdbId,
                onBackClick = { navController.popBackStack() },
                onMovieClick = { id ->
                    navController.navigate(Screen.MovieDetail.createRoute(id))
                }
            )
        }

        composable(
            route = Screen.MovieList.route,
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: return@composable
            MovieListScreen(
                category = category,
                onMovieClick = { imdbId ->
                    navController.navigate(Screen.MovieDetail.createRoute(imdbId))
                },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
