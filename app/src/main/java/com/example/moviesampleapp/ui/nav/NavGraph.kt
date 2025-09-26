package com.example.moviesampleapp.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.moviesampleapp.ui.screens.MovieDetailScreen
import com.example.moviesampleapp.ui.screens.MovieListScreen
import com.example.moviesampleapp.ui.screens.BookMarksScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "list") {
        composable("list") {
            MovieListScreen(
                onMovieClick = {
                        id->
                    navController.navigate("detail/$id")
                },
                bookMarksScreen = {
                    id ->
                    navController.navigate("bookmarks")
                }
            )
        }
        composable("bookmarks") {
            BookMarksScreen(
                onBack = {
                    navController.clearBackStack("list")
                    navController.navigate("list")
                }
            )
        }
        composable(
            "detail/{movieId}",
            arguments = listOf(navArgument("movieId") { type = NavType.StringType })
        ) {
            MovieDetailScreen(
                onBack = {
                    navController.clearBackStack("list")
                    navController.navigate("list")
                }
            )
        }
    }
}