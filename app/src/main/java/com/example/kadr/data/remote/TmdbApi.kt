package com.example.kadr.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface TmdbApi {
    @GET("movie/popular")
    suspend fun GetPopularMovies(
        @Query("language") language: String = "ru-RU",
        @Query("page") page: Int = 1
    ): MoviesResponse

    @GET("movie/upcoming")
    suspend fun GetUpcomingMovies(
        @Query("language") language: String = "ru-RU",
        @Query("page") page: Int = 1
    ) : MoviesResponse
}