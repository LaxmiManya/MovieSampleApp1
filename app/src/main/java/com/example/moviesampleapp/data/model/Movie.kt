package com.example.moviesampleapp.data.model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class Movie(
    val id: String,
    val title: String,
    @SerializedName("release_date")
    val releaseDate: String?,
    val rating: Rating,
    val description: String?,
    @SerializedName("poster_url")
    val poster: String?,
    val isBookMarked : Boolean = false
)

@Serializable
data class Rating(
    val imdb: String
)