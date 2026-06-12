package com.example.moviecatalog.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devraul.moviecatalog.entity.MovieEntity

@Composable
fun MovieDetailScreen(
    movie: MovieEntity,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        IconButton(
            onClick = onBack
        ) {

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Voltar"
            )

        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "🎬 ${movie.title}",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "${movie.genre} • ${movie.year}",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        HorizontalDivider()

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = movie.description
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onEdit,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("✏️ Editar Filme")

        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onDelete,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("🗑️ Excluir Filme")

        }
    }
}