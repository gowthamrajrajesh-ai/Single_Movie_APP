package com.example.movieapp.data.api

import com.example.movieapp.dataclass.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface OmdbApi {
    @GET("/")
    suspend fun searchmovies(
        @Query("i") IMDB: String,
        @Query("apikey") apikey:String,

        ): MovieResponse
}