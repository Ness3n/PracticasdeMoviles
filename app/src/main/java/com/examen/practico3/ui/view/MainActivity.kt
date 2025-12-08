package com.examen.practico3.ui.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.examen.practico3.data.remote.RetrofitClient
import com.examen.practico3.data.repository.MovieRepository
import com.examen.practico3.domain.usecase.GetMovieDetailUseCase
import com.examen.practico3.ui.theme.Examenpractico3Theme
import com.examen.practico3.ui.viewmodel.MovieUiState
import com.examen.practico3.ui.viewmodel.MovieViewModel
import com.examen.practico3.ui.viewmodel.MovieViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val apiService = RetrofitClient.getOmdbApiService()
        val repository = MovieRepository(apiService)
        val useCase = GetMovieDetailUseCase(repository)
        val viewModelFactory = MovieViewModelFactory(useCase)

        setContent {
            Examenpractico3Theme {
                val viewModel: MovieViewModel = viewModel(factory = viewModelFactory)
                val uiState by viewModel.uiState.collectAsState()
                if (uiState is MovieUiState.Empty) {
                    viewModel.loadMovieDetail("tt3896198")
                }
                MovieDetailScreen(uiState = uiState)
            }
        }
    }
}
@androidx.compose.runtime.Composable
fun MovieDetailScreen(uiState: MovieUiState) {
    when (uiState) {
        is MovieUiState.Empty -> { /* Texto de Bienvenida */ }
        is MovieUiState.Loading -> { /* CircularProgressIndicator */ }
        is MovieUiState.Success -> {
        }
        is MovieUiState.Error -> { /* Texto de Error */ }
    }
}