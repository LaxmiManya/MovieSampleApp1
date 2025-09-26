package com.example.moviesampleapp.data.local

import androidx.room.*
import com.example.moviesampleapp.data.model.Movie
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDao{

    @Query("SELECT * FROM bookmarks")
    fun getBookmarks(): Flow<List<MovieEntity>>

    @Insert()
    suspend fun insert(movie: MovieEntity)

    @Delete
    suspend fun delete(movie: MovieEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE id = :id)")
    suspend fun isBookmarked(id: String): Boolean

}