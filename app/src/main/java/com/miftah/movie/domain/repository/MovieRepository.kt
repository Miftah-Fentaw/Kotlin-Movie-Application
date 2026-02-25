package com.miftah.movie.domain.repository

import androidx.paging.PagingData
import com.miftah.movie.domain.model.Movie
import com.miftah.movie.domain.model.MovieDetail
import com.miftah.movie.util.Resource
import kotlinx.coroutines.flow.Flow

interface MovieRepository {

    /** Browse movies by keyword/category (backed by OMDB ?s= search) */
    fun browseMovies(query: String): Flow<PagingData<Movie>>

    /** Search movies by user-entered query */
    fun searchMovies(query: String): Flow<PagingData<Movie>>

    /** Get full movie detail by IMDb ID (e.g. "tt0232500") */
    suspend fun getMovieDetail(imdbId: String): Resource<MovieDetail>
}
