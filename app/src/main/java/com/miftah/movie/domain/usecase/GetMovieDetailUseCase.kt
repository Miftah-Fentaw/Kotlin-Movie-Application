package com.miftah.movie.domain.usecase

import com.miftah.movie.domain.model.MovieDetail
import com.miftah.movie.domain.repository.MovieRepository
import com.miftah.movie.util.Resource
import javax.inject.Inject

class GetMovieDetailUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    /** @param imdbId  e.g. "tt0232500" */
    suspend operator fun invoke(imdbId: String): Resource<MovieDetail> {
        return repository.getMovieDetail(imdbId)
    }
}
