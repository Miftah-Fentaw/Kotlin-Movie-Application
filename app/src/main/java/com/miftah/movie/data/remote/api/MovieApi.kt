package com.miftah.movie.data.remote.api

import com.miftah.movie.data.remote.dto.OmdbDetailDto
import com.miftah.movie.data.remote.dto.OmdbSearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApi {

    /**
     * Search for movies by title keyword.
     * https://www.omdbapi.com/?s=batman&type=movie&page=1
     */
    @GET(".")
    suspend fun searchMovies(
        @Query("s") query: String,
        @Query("type") type: String = "movie",
        @Query("page") page: Int = 1,
    ): OmdbSearchResponseDto

    /**
     * Get full movie details by IMDb ID.
     * https://www.omdbapi.com/?i=tt1285016&plot=full
     */
    @GET(".")
    suspend fun getMovieById(
        @Query("i") imdbId: String,
        @Query("plot") plot: String = "full",
    ): OmdbDetailDto

    /**
     * Get movie detail by exact title (fallback for detail lookup).
     * https://www.omdbapi.com/?t=Inception&plot=full
     */
    @GET(".")
    suspend fun getMovieByTitle(
        @Query("t") title: String,
        @Query("plot") plot: String = "full",
    ): OmdbDetailDto
}
