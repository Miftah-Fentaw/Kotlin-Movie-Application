package com.miftah.movie.presentation.moviedetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailScreen(
    imdbId: String,
    onBackClick: () -> Unit,
    onMovieClick: (String) -> Unit, // Kept for signature, though OMDB has no similar movies
    viewModel: MovieDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(imdbId) {
        viewModel.loadMovieDetail(imdbId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                title = {
                    Text(uiState.movieDetail?.title ?: "Movie Detail")
                }
            )
        }
    ) { padding ->
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }

            uiState.error != null -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentAlignment = Alignment.Center
                ) { Text(uiState.error ?: "Unknown error") }
            }

            uiState.movieDetail != null -> {
                val detail = uiState.movieDetail!!

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .verticalScroll(rememberScrollState())
                ) {
                    
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        // Poster
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .width(140.dp)
                                .height(210.dp)
                        ) {
                            AsyncImage(
                                model = detail.posterUrl,
                                contentDescription = "Poster",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        
                        Spacer(modifier = Modifier.width(16.dp))
                        
                        // Title and short info
                        Column {
                            Text(detail.title, style = MaterialTheme.typography.headlineSmall)
                            Spacer(Modifier.height(8.dp))
                            
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Star,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text(detail.imdbRating ?: "N/A", fontWeight = FontWeight.Bold)
                            }
                            
                            Spacer(Modifier.height(8.dp))
                            Text("Year: ${detail.year}", style = MaterialTheme.typography.bodyMedium)
                            Text("Rated: ${detail.rated ?: "N/A"}", style = MaterialTheme.typography.bodyMedium)
                            Text("Runtime: ${detail.runtime ?: "N/A"}", style = MaterialTheme.typography.bodyMedium)
                            Text("Director: ${detail.director ?: "N/A"}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }

                    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                        
                        // Genres
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(detail.genres) { genre ->
                                SuggestionChip(onClick = {}, label = { Text(genre.name) })
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        // Plot
                        Text("Plot", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(detail.plot ?: "No plot available.", style = MaterialTheme.typography.bodyMedium)

                        Spacer(Modifier.height(16.dp))
                        
                        // Actors
                        if (detail.actors.isNotEmpty()) {
                            Text("Cast", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(4.dp))
                            Text(detail.actors.joinToString(", "), style = MaterialTheme.typography.bodyMedium)
                            Spacer(Modifier.height(16.dp))
                        }

                        // Other Ratings
                        if (detail.ratings.isNotEmpty()) {
                            Text("Other Ratings", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(4.dp))
                            detail.ratings.forEach { rating ->
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(rating.source, style = MaterialTheme.typography.bodyMedium)
                                    Text(rating.value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                                }
                            }
                            Spacer(Modifier.height(16.dp))
                        }
                        
                        // Additional Details
                        Text("Details", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text("Awards: ${detail.awards ?: "N/A"}", style = MaterialTheme.typography.bodyMedium)
                        Text("Box Office: ${detail.boxOffice ?: "N/A"}", style = MaterialTheme.typography.bodyMedium)
                        Text("Language: ${detail.language ?: "N/A"}", style = MaterialTheme.typography.bodyMedium)
                        Text("Country: ${detail.country ?: "N/A"}", style = MaterialTheme.typography.bodyMedium)

                        Spacer(Modifier.height(24.dp))
                    }
                }
            }
        }
    }
}
