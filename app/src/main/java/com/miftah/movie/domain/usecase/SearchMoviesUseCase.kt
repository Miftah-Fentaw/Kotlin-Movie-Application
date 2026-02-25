package com.miftah.movie.domain.usecase

import androidx.paging.PagingData
import com.miftah.movie.domain.model.Movie
import com.miftah.movie.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(query: String): Flow<PagingData<Movie>> {
        return repository.searchMovies(query)
    }
}
