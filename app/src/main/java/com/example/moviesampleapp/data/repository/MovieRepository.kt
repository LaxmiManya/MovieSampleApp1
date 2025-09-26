package com.example.moviesampleapp.data.repository

import com.example.moviesampleapp.data.model.Movie
import com.example.moviesampleapp.data.local.MovieDao
import com.example.moviesampleapp.data.local.toEntity
import com.example.moviesampleapp.data.remote.MovieApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MovieRepository @Inject constructor(
    private val api: MovieApi,
    private val dao: MovieDao
) {
    suspend fun fetchMovies(): List<Movie> = api.getMovies()

    suspend fun fetchMovie(id: String): Movie = api.getMovie(id)

    suspend fun bookmark(movie: Movie){
        val movieEntity = movie.copy(
            isBookMarked = true
        ).toEntity()
        dao.insert(movieEntity)
    }
    suspend fun unbookmark(movie: Movie){
        dao.delete(movie.toEntity())
    }
    fun getBookmarkedmovies():Flow<List<Movie>> =
        dao.getBookmarks().map{ list-> list.map{ it.toDomain() } }

    suspend fun isBookmarked(id: String): Boolean =
        dao.isBookmarked(id)
}