package com.example.moviesampleapp.viewmodels

import androidx.lifecycle.ViewModel
import com.example.moviesampleapp.data.repository.MovieRepository
import javax.inject.Inject


class BookmarksViewModel @Inject constructor(
    private val repo: MovieRepository,
) : ViewModel(){




}