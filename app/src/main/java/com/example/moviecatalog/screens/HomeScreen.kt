package com.example.moviecatalog.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devraul.moviecatalog.entity.MovieEntity
import com.example.moviecatalog.components.MovieCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    movies: List<MovieEntity>,
    onAddMovie: () -> Unit,
    onMovieClick: (Int) -> Unit
) {

    Scaffold(

        topBar = {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp),

                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Movie Catalog",
                    style = MaterialTheme.typography.headlineLarge
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "Seu catálogo pessoal de filmes",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

            }
        },

        floatingActionButton = {

            FloatingActionButton(
                onClick = onAddMovie
            ) {

                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Adicionar Filme"
                )

            }
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            items(movies) { movie ->

                MovieCard(
                    movie = movie,
                    onClick = {
                        onMovieClick(movie.id)
                    }
                )

            }
        }
    }
}