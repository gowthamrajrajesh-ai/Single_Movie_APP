package com.example.movieapp.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstsnce {
    private const val baseurl="https://www.omdbapi.com/"
    val apikey: OmdbApi by lazy {
    Retrofit.Builder()
        .baseUrl(baseurl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(OmdbApi::class.java)
    }


}