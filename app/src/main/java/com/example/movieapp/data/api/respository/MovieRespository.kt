package com.example.movieapp.data.api.respository

import com.example.movieapp.data.api.RetrofitInstsnce
import com.example.movieapp.dataclass.MovieResponse

class MovieRespository {
    suspend fun getthemovies(imdb: String,apikey: String): MovieResponse{
        return RetrofitInstsnce.apikey.searchmovies(imdb,apikey)
    }

}