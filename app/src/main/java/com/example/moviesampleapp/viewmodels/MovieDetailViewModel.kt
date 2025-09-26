package com.example.moviesampleapp.viewmodels

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.moviesampleapp.data.model.Movie
import com.example.moviesampleapp.data.repository.MovieRepository
import com.example.moviesampleapp.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val repo: MovieRepository,
    savedStateHandle: SavedStateHandle
):ViewModel() {
    private val _ui = MutableStateFlow<UiState<Movie>>(UiState.Loading)
    val ui: StateFlow<UiState<Movie>> = _ui

    private val movieId = savedStateHandle.get<String>("movieId") ?: ""

    val toggleIcon = mutableStateOf(Icons.Default.FavoriteBorder)

    val isBookMarked = mutableStateOf(false)

    init {
        fetch()
        viewModelScope.launch {
            val bookMarked = repo.isBookmarked(movieId)
            if (bookMarked) {
                toggleIcon.value = Icons.Default.Favorite
                isBookMarked.value = true
            }
            else{
                toggleIcon.value = Icons.Default.FavoriteBorder
                isBookMarked.value = false
            }
        }
    }

    private fun fetch(){
        viewModelScope.launch{
            try{
                val movie = repo.fetchMovie(movieId)
                _ui.value = UiState.Success(movie)
            } catch (e: Exception){
                _ui.value = UiState.Error(e.message)
            }
        }
    }

    fun toggleBookmark(movie: Movie) =
        viewModelScope.launch{
            val bookMarked = repo.isBookmarked(movie.id)
            if (!bookMarked) {
                repo.bookmark(movie)
                toggleIcon.value = Icons.Default.Favorite
                isBookMarked.value = true
            }
            else{
                repo.unbookmark(movie)
                toggleIcon.value = Icons.Default.FavoriteBorder
                isBookMarked.value = false
            }
        }
}