package com.miftah.movie.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.miftah.movie.data.mapper.toDomain
import com.miftah.movie.data.paging.MoviePagingSource
import com.miftah.movie.data.remote.api.MovieApi
import com.miftah.movie.domain.model.Movie
import com.miftah.movie.domain.model.MovieDetail
import com.miftah.movie.domain.repository.MovieRepository
import com.miftah.movie.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val api: MovieApi
) : MovieRepository {

    private fun createPager(apiCall: suspend (Int) -> List<Movie>): Flow<PagingData<Movie>> =
        Pager(
            config = PagingConfig(
                pageSize = 10,          // OMDB returns exactly 10 results per page
                prefetchDistance = 3,
                enablePlaceholders = false,
            ),
            pagingSourceFactory = { MoviePagingSource(apiCall) }
        ).flow

    override fun browseMovies(query: String): Flow<PagingData<Movie>> = createPager { page ->
        val response = api.searchMovies(query = query, page = page)
        if (response.response == "True") {
            response.search?.map { it.toDomain() } ?: emptyList()
        } else {
            emptyList()
        }
    }

    override fun searchMovies(query: String): Flow<PagingData<Movie>> = browseMovies(query)

    override suspend fun getMovieDetail(imdbId: String): Resource<MovieDetail> {
        return try {
            val dto = api.getMovieById(imdbId)
            if (dto.response == "True") {
                Resource.Success(dto.toDomain())
            } else {
                Resource.Error(dto.error ?: "Movie not found")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "An unexpected error occurred")
        }
    }
}
