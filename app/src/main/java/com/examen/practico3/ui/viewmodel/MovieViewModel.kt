package com.examen.practico3.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.examen.practico3.data.model.MovieDetail
import com.examen.practico3.domain.usecase.GetMovieDetailUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
sealed class MovieUiState {
    object Loading : MovieUiState()
    data class Success(val movie: MovieDetail) : MovieUiState()
    data class Error(val message: String) : MovieUiState()
    object Empty : MovieUiState()
}

class MovieViewModel(private val getMovieDetailUseCase: GetMovieDetailUseCase) : ViewModel() {

    private val _uiState = MutableStateFlow<MovieUiState>(MovieUiState.Empty)
    val uiState: StateFlow<MovieUiState> = _uiState

    fun loadMovieDetail(imdbId: String) {
        viewModelScope.launch {
            _uiState.value = MovieUiState.Loading
            val result = getMovieDetailUseCase(imdbId)

            result.onSuccess { movieDetail ->
                _uiState.value = MovieUiState.Success(movieDetail)
            }.onFailure { exception ->
                _uiState.value = MovieUiState.Error(exception.message ?: "Error de red desconocido")
            }
        }
    }
}