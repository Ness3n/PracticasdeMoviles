package com.examen.practico3.data.repository

import com.examen.practico3.data.model.MovieDetail
import com.examen.practico3.data.remote.OmdbApiService

class MovieRepository(private val apiService: OmdbApiService) {
    private val API_KEY = "ebcb66c3"
    suspend fun fetchMovieDetail(imdbId: String): MovieDetail {
        return apiService.getMovieDetail(imdbId, API_KEY)
    }
}