package com.examen.practico3.data.remote

import com.examen.practico3.data.model.MovieDetail
import retrofit2.http.GET
import retrofit2.http.Query

interface OmdbApiService {
    @GET("/")
    suspend fun getMovieDetail(
        @Query("i") imdbId: String,
        @Query("apikey") apiKey: String
    ): MovieDetail
}