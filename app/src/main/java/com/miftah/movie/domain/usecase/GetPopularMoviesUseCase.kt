package com.miftah.movie.domain.usecase

import androidx.paging.PagingData
import com.miftah.movie.domain.model.Movie
import com.miftah.movie.domain.repository.MovieRepository
import com.miftah.movie.util.Constants
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Browse movies by category using OMDB keyword search.
 * Since OMDB has no discover/popular endpoints, we map category keys
 * to curated search queries (defined in Constants.CATEGORY_QUERIES).
 */
class BrowseMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(category: String): Flow<PagingData<Movie>> {
        val query = Constants.CATEGORY_QUERIES[category] ?: category
        return repository.browseMovies(query)
    }
}
