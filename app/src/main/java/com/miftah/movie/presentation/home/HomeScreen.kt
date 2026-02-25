package com.miftah.movie.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.miftah.movie.presentation.components.MovieRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onMovieClick: (String) -> Unit,   // now passes imdbId (String)
    onSeeAllClick: (String) -> Unit,
    onSearchClick: () -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val popular = viewModel.popularMovies.collectAsLazyPagingItems()
    val action = viewModel.actionMovies.collectAsLazyPagingItems()
    val comedy = viewModel.comedyMovies.collectAsLazyPagingItems()
    val drama = viewModel.dramaMovies.collectAsLazyPagingItems()
    val thriller = viewModel.thrillerMovies.collectAsLazyPagingItems()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "🎬 CineVerse",
                        style = MaterialTheme.typography.headlineSmall
                    )
                },
                actions = {
                    IconButton(onClick = onSearchClick) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            MovieRow(
                title = "⭐ Popular",
                movies = popular,
                onMovieClick = onMovieClick,
                onSeeAllClick = { onSeeAllClick("popular") },
            )
            MovieRow(
                title = "💥 Action",
                movies = action,
                onMovieClick = onMovieClick,
                onSeeAllClick = { onSeeAllClick("action") },
            )
            MovieRow(
                title = "😂 Comedy",
                movies = comedy,
                onMovieClick = onMovieClick,
                onSeeAllClick = { onSeeAllClick("comedy") },
            )
            MovieRow(
                title = "🎭 Drama",
                movies = drama,
                onMovieClick = onMovieClick,
                onSeeAllClick = { onSeeAllClick("drama") },
            )
            MovieRow(
                title = "😱 Thriller",
                movies = thriller,
                onMovieClick = onMovieClick,
                onSeeAllClick = { onSeeAllClick("thriller") },
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
