package com.example.moviesampleapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material3.TopAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.moviesampleapp.data.model.Movie
import com.example.moviesampleapp.ui.components.MovieeRow
import com.example.moviesampleapp.util.UiState
import com.example.moviesampleapp.viewmodels.MovieListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieListScreen(
    onMovieClick:(String)-> Unit,
    bookMarksScreen:(String)-> Unit,
    vm: MovieListViewModel = hiltViewModel()
) {
    val uiState by vm.uiState.collectAsState()
    val query by vm.query.collectAsState()
    val filtered by vm.filteredMovies.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Movies List") },
                modifier = Modifier.padding(start = 8.dp),
                actions = {
                    IconButton(onClick = {
                        bookMarksScreen("")
                    }) {
                        Icon(Icons.Default.List,
                            contentDescription = "Filter")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(
                top = paddingValues.calculateTopPadding(),
                bottom = paddingValues.calculateBottomPadding()
            ).padding(horizontal = 24.dp)
        ){
            OutlinedTextField(
                value = query,
                onValueChange = {vm.setQuery(it)},
                placeholder = { Text("Search") },
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search"
                    )
                }
            )

            when(uiState) {
                is UiState.Loading -> LoadingScreen()
                is UiState.Error -> Text("Error: ${(uiState as UiState.Error).message}")
                is UiState.Success -> {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        items(
                            filtered
                        ) { movie ->
                            MovieeRow(
                                movie = movie,
                                vm = vm,
                                onClick = { onMovieClick(movie.id) },
                            )
                        }
                    }
                }
            }
        }

    }
}