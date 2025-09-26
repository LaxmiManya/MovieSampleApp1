package com.example.moviesampleapp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.moviesampleapp.data.model.Movie
import com.example.moviesampleapp.viewmodels.MovieListViewModel

@Composable
fun MovieeRow(
    movie: Movie,
    vm : MovieListViewModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    var isbookmarked by remember {
        mutableStateOf(movie.isBookMarked)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable{ onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ){
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            AsyncImage(
                model = movie.poster,
                contentDescription = movie.title,
                modifier = Modifier.size(56.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.FillBounds
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = movie.title,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = movie.releaseDate ?: "",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = movie.rating.imdb,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            IconButton(onClick = {
                vm.toggleBookmark(movie)
                isbookmarked = !isbookmarked
            }) {
                Icon(imageVector = if (isbookmarked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Bookmark",
                    tint = if (isbookmarked) Color.Red else Color.Black
                )
            }
        }
    }
}