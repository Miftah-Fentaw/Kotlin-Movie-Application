package com.miftah.movie.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.miftah.movie.domain.model.Movie
import com.miftah.movie.domain.usecase.BrowseMoviesUseCase
import com.miftah.movie.util.Constants
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    browseMoviesUseCase: BrowseMoviesUseCase,
) : ViewModel() {

    // Each category is a keyword-driven OMDB search
    val popularMovies: StateFlow<PagingData<Movie>> = browseMoviesUseCase(Constants.CATEGORY_POPULAR)
        .cachedIn(viewModelScope)
        .stateIn(viewModelScope, SharingStarted.Lazily, PagingData.empty())

    val actionMovies: StateFlow<PagingData<Movie>> = browseMoviesUseCase(Constants.CATEGORY_ACTION)
        .cachedIn(viewModelScope)
        .stateIn(viewModelScope, SharingStarted.Lazily, PagingData.empty())

    val comedyMovies: StateFlow<PagingData<Movie>> = browseMoviesUseCase(Constants.CATEGORY_COMEDY)
        .cachedIn(viewModelScope)
        .stateIn(viewModelScope, SharingStarted.Lazily, PagingData.empty())

    val dramaMovies: StateFlow<PagingData<Movie>> = browseMoviesUseCase(Constants.CATEGORY_DRAMA)
        .cachedIn(viewModelScope)
        .stateIn(viewModelScope, SharingStarted.Lazily, PagingData.empty())

    val thrillerMovies: StateFlow<PagingData<Movie>> = browseMoviesUseCase(Constants.CATEGORY_THRILLER)
        .cachedIn(viewModelScope)
        .stateIn(viewModelScope, SharingStarted.Lazily, PagingData.empty())
}
