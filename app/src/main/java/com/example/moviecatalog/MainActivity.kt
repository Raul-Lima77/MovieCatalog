package com.example.moviecatalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.devraul.moviecatalog.entity.MovieEntity
import com.devraul.moviecatalog.viewmodel.MovieViewModel
import com.example.moviecatalog.screens.AddMovieScreen
import com.example.moviecatalog.screens.EditMovieScreen
import com.example.moviecatalog.screens.MovieDetailScreen
import com.example.moviecatalog.ui.screens.HomeScreen
import com.example.moviecatalog.ui.theme.MovieCatalogTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val viewModel = MovieViewModel(this)

        viewModel.loadInitialData()

        setContent {

            MovieCatalogTheme {

                var currentScreen by remember {
                    mutableStateOf("home")
                }

                var selectedMovie by remember {
                    mutableStateOf<MovieEntity?>(null)
                }

                var movies by remember {
                    mutableStateOf(viewModel.getAllMovies())
                }

                when (currentScreen) {

                    "home" -> {

                        HomeScreen(
                            movies = movies,

                            onAddMovie = {
                                currentScreen = "add"
                            },

                            onMovieClick = { id ->

                                selectedMovie =
                                    viewModel.getMovieById(id)

                                currentScreen = "details"
                            }
                        )
                    }

                    "add" -> {

                        AddMovieScreen(

                            onBack = {
                                currentScreen = "home"
                            },

                            onSave = { movie ->

                                viewModel.insert(movie)

                                movies = viewModel.getAllMovies()

                                currentScreen = "home"
                            }
                        )
                    }

                    "details" -> {

                        selectedMovie?.let { movie ->

                            MovieDetailScreen(

                                movie = movie,

                                onBack = {
                                    currentScreen = "home"
                                },

                                onEdit = {
                                    currentScreen = "edit"
                                },

                                onDelete = {

                                    viewModel.delete(movie)

                                    movies = viewModel.getAllMovies()

                                    currentScreen = "home"
                                }
                            )
                        }
                    }

                    "edit" -> {

                        selectedMovie?.let { movie ->

                            EditMovieScreen(

                                movie = movie,

                                onBack = {
                                    currentScreen = "details"
                                },

                                onSave = { updatedMovie ->

                                    viewModel.update(updatedMovie)

                                    movies =
                                        viewModel.getAllMovies()

                                    selectedMovie =
                                        viewModel.getMovieById(
                                            updatedMovie.id
                                        )

                                    currentScreen = "details"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}