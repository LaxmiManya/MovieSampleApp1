package com.example.moviesampleapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.moviesampleapp.ui.components.MovieeRow
import com.example.moviesampleapp.util.UiState
import com.example.moviesampleapp.viewmodels.BookmarksViewModel
import com.example.moviesampleapp.viewmodels.MovieListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookMarksScreen(
    onBack:()-> Unit,
    bookmarksViewModel: MovieListViewModel = hiltViewModel()
)
{

    val bookMarksList = bookmarksViewModel.bookMarksFlow.collectAsState(emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bookmarked Movies") },
                navigationIcon = { IconButton(onClick = {onBack.invoke()}) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                } }
            )
        }
    ){ paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(
                bookMarksList.value
            ) { movie ->
                MovieeRow(
                    movie = movie,
                    vm = bookmarksViewModel,
                    onClick = {  },
                )
            }
        }
    }
}