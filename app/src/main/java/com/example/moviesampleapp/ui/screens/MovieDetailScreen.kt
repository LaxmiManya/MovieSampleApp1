package com.example.moviesampleapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.moviesampleapp.util.UiState
import com.example.moviesampleapp.viewmodels.MovieDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieDetailScreen(
    onBack: () -> Unit,
    vm: MovieDetailViewModel = hiltViewModel()
) {
    val ui by vm.ui.collectAsState()

    when (ui) {
        is UiState.Loading -> LoadingScreen()
        is UiState.Error -> Text("Error: ${(ui as UiState.Error).message}")
        is UiState.Success -> {
            val movie = (ui as UiState.Success).data
            Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                TopAppBar(
                    title = { Text(movie.title) },
                    navigationIcon = {
                        IconButton(onBack) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    },
                    actions = {
                        IconButton(onClick = { vm.toggleBookmark(movie)}) {
                            Icon(imageVector = vm.toggleIcon.value,
                                contentDescription = "Bookmark",
                                tint = if (vm.isBookMarked.value) Color.Red else Color.Black
                            )
                        }
                    }
                )
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Spacer(modifier = Modifier.height(24.dp))
                    AsyncImage(
                        model = movie.poster,
                        contentDescription = movie.title,
                        modifier = Modifier.fillMaxWidth().height(300.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = movie.title, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Release: ${movie.releaseDate ?: "N/A"}")
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Rating: ${movie.rating.imdb}")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Description:",
                        fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.Bold
                    )
                    Text(text = movie.description ?: "No description")
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}