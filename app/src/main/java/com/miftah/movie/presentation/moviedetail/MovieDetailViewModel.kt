package com.miftah.movie.presentation.moviedetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.miftah.movie.domain.model.MovieDetail
import com.miftah.movie.domain.usecase.GetMovieDetailUseCase
import com.miftah.movie.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MovieDetailUiState(
    val isLoading: Boolean = false,
    val movieDetail: MovieDetail? = null,
    val error: String? = null,
)

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val getMovieDetailUseCase: GetMovieDetailUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MovieDetailUiState())
    val uiState: StateFlow<MovieDetailUiState> = _uiState.asStateFlow()

    /** @param imdbId  e.g. "tt0232500" */
    fun loadMovieDetail(imdbId: String) {
        viewModelScope.launch {
            _uiState.value = MovieDetailUiState(isLoading = true)
            when (val result = getMovieDetailUseCase(imdbId)) {
                is Resource.Success -> {
                    _uiState.value = MovieDetailUiState(movieDetail = result.data)
                }
                is Resource.Error -> {
                    _uiState.value = MovieDetailUiState(error = result.message)
                }
                is Resource.Loading -> Unit
            }
        }
    }
}
