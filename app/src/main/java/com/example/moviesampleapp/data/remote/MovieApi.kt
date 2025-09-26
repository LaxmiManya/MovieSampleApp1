package com.example.moviesampleapp.data.remote

import com.example.moviesampleapp.data.model.Movie
import retrofit2.http.GET
import retrofit2.http.Path

interface MovieApi{
    @GET("movies")
    suspend fun getMovies(): List<Movie>

    @GET("movies/{id}")
    suspend fun getMovie(
        @Path("id")
        id: String
    ) : Movie
}