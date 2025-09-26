package com.example.moviesampleapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.moviesampleapp.data.model.Movie
import com.example.moviesampleapp.data.model.Rating

@Entity(tableName = "bookmarks")
data class MovieEntity(
    @PrimaryKey val id: String,
    val title: String,
    val releaseDate: String?,
    val rating: String,
    val description: String?,
    val poster: String?,
    val isBookmarked : Boolean
){
    fun toDomain()= Movie(
        id = id,
        title = title,
        releaseDate = releaseDate,
        rating = Rating(imdb = rating),
        description = description,
        poster = poster,
        isBookMarked = isBookmarked
    )
}

fun Movie.toEntity() =
    MovieEntity(
        id = id,
        title = title,
        releaseDate = releaseDate,
        rating = rating.imdb,
        description = description,
        poster = poster,
        isBookmarked = isBookMarked
    )