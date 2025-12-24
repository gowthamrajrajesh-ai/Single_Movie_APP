package com.example.movieapp.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.Contants
import com.example.movieapp.data.api.respository.MovieRespository
import com.example.movieapp.dataclass.MovieResponse
import kotlinx.coroutines.launch

class MovieViewModel: ViewModel() {

    private val respository= MovieRespository()
      val _movie= MutableLiveData<MovieResponse>()
    val movie: LiveData<MovieResponse> = _movie





    init {
        fetchmovies()
    }



    fun fetchmovies(){
        viewModelScope.launch {
            try {
            val response=respository.getthemovies(Contants.imdb, Contants.apikey)
            _movie.value =response
                Log.e("LOG_API_SUCCESS",response.response)
                Log.e("LOG_API_SUCCESS",response.toString())
            }
            catch (e: Exception){
                Log.e("LOG_API_FAILS",e.message.toString())

            }
        }

    }




}