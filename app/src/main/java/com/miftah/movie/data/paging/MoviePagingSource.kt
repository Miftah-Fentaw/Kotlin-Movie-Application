package com.miftah.movie.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.miftah.movie.domain.model.Movie

/**
 * Generic Paging 3 source for OMDB. The API call lambda must handle the
 * page number and return the list of domain Movie objects for that page.
 *
 * OMDB search supports `&page=N` (1-based). Max 10 results per page.
 * totalResults is available in the response but we rely on empty list
 * to detect the last page.
 */
class MoviePagingSource(
    private val apiCall: suspend (page: Int) -> List<Movie>
) : PagingSource<Int, Movie>() {

    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page = params.key ?: 1
        return try {
            val movies = apiCall(page)
            LoadResult.Page(
                data = movies,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (movies.isEmpty()) null else page + 1,
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
