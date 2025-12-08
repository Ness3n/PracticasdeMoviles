package com.examen.practico3.domain.usecase

import com.examen.practico3.data.model.MovieDetail
import com.examen.practico3.data.repository.MovieRepository

class GetMovieDetailUseCase(private val repository: MovieRepository) {

    suspend operator fun invoke(imdbId: String): Result<MovieDetail> {
        return try {
            val detail = repository.fetchMovieDetail(imdbId)
            if (detail.response == "False") {
                Result.failure(Exception(detail.error ?: "Error desconocido al obtener película"))
            } else {
                Result.success(detail)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}