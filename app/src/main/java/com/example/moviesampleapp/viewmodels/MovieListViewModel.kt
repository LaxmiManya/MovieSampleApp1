package com.example.moviesampleapp.viewmodels

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.moviesampleapp.data.model.Movie
import com.example.moviesampleapp.data.repository.MovieRepository
import com.example.moviesampleapp.util.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class SortOption{
    TITLE,RELEASE,RATING
}

@HiltViewModel
class MovieListViewModel @Inject constructor(
    private val repo: MovieRepository
) : ViewModel(){

    private val _uiState = MutableStateFlow<UiState<List<Movie>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Movie>>> = _uiState.asStateFlow()

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query

    private val _sort = MutableStateFlow(SortOption.TITLE)
    val sort: StateFlow<SortOption> = _sort

    val toggleIcon = mutableStateOf(Icons.Default.FavoriteBorder)

    val bookMarksFlow = repo.getBookmarkedmovies()

    init{
        refresh()
    }
    fun setQuery(q: String){
        _query.value = q
    }

    fun refresh(){
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try{
                val movies = repo.fetchMovies().map { movie: Movie ->
                    movie.copy(isBookMarked = repo.isBookmarked(movie.id))
                }
                _uiState.value = UiState.Success(movies)
            } catch (e: Exception){
                _uiState.value = UiState.Error(e.localizedMessage ?: "Unknown")
            }
        }
    }

    val filteredMovies: Flow<List<Movie>> = combine(uiState,query,sort){
            state,q,s ->
        val list = when(state){
            is UiState.Success -> state.data
            else -> emptyList()
        }
        var filtered = if(q.isBlank()) list else list.filter {it.title.contains(q,true)}
        filtered = when (s){
            SortOption.TITLE -> filtered.sortedBy { it.title.lowercase() }
            SortOption.RELEASE -> filtered.sortedByDescending { it.releaseDate ?: "" }
            SortOption.RATING -> filtered.sortedByDescending { it.rating.imdb }
            else -> TODO()
        }
        filtered
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun toggleBookmark(movie: Movie){
        viewModelScope.launch{
            val bookmarked = repo.isBookmarked(movie.id)
            if (!bookmarked) {
                toggleIcon.value = Icons.Default.Favorite
                repo.bookmark(movie)
            }
            else{
                toggleIcon.value = Icons.Default.FavoriteBorder
                repo.unbookmark(movie)
            }
        }
    }

}