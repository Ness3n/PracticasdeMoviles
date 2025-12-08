package com.examen.practico3.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.examen.practico3.domain.usecase.GetMovieDetailUseCase

/**
 * Factory personalizada para instanciar MovieViewModel con sus dependencias.
 */
class MovieViewModelFactory(private val getMovieDetailUseCase: GetMovieDetailUseCase) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MovieViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MovieViewModel(getMovieDetailUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}