package com.miftah.movie.presentation.movielist

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.miftah.movie.presentation.components.MovieCard

private fun String.toCategoryTitle(): String = when (this) {
    "popular" -> "⭐ Popular"
    "now_playing" -> "🎭 Now Playing"
    "top_rated" -> "🏆 Top Rated"
    "upcoming" -> "🗓️ Upcoming"
    "trending" -> "🔥 Trending"
    else -> this
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieListScreen(
    category: String,
    onMovieClick: (String) -> Unit,
    onBackClick: () -> Unit,
    viewModel: MovieListViewModel = hiltViewModel(),
) {
    LaunchedEffect(category) {
        viewModel.loadMoviesForCategory(category)
    }

    val movies = viewModel.movies.collectAsLazyPagingItems()

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                title = { Text(category.toCategoryTitle()) }
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(
                count = movies.itemCount,
                key = movies.itemKey { it.imdbId }
            ) { index ->
                val movie = movies[index]
                if (movie != null) {
                    MovieCard(
                        movie = movie,
                        onClick = { onMovieClick(movie.imdbId) },
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}
