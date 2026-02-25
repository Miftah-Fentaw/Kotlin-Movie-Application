package com.miftah.movie.presentation.movielist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.miftah.movie.domain.model.Movie
import com.miftah.movie.domain.usecase.BrowseMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val browseMoviesUseCase: BrowseMoviesUseCase,
) : ViewModel() {

    private val _movies = MutableStateFlow<PagingData<Movie>>(PagingData.empty())
    val movies: StateFlow<PagingData<Movie>> = _movies.asStateFlow()

    fun loadMoviesForCategory(category: String) {
        viewModelScope.launch {
            browseMoviesUseCase(category)
                .cachedIn(viewModelScope)
                .collect { _movies.value = it }
        }
    }
}
