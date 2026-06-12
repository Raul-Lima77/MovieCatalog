package com.example.moviecatalog.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.devraul.moviecatalog.entity.MovieEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddMovieScreen(
    onSave: (MovieEntity) -> Unit,
    onBack: () -> Unit
) {

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    val genres = listOf(
        "Ação",
        "Aventura",
        "Comédia",
        "Drama",
        "Fantasia",
        "Ficção Científica",
        "Romance",
        "Suspense",
        "Terror"
    )

    val years = (1950..2035).reversed().toList()

    var selectedGenre by remember {
        mutableStateOf(genres.first())
    }

    var selectedYear by remember {
        mutableIntStateOf(2025)
    }

    var genreExpanded by remember {
        mutableStateOf(false)
    }

    var yearExpanded by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        IconButton(
            onClick = onBack,
            modifier = Modifier.align(Alignment.Start)
        ) {

            Surface(
                shape = RoundedCornerShape(12.dp),
                tonalElevation = 4.dp
            ) {

                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Voltar",
                    modifier = Modifier.padding(8.dp)
                )

            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Novo Filme",
            style = MaterialTheme.typography.displaySmall
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Adicione um filme ao catálogo",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))

        HorizontalDivider()

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Título") },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(18.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                focusedLabelColor = MaterialTheme.colorScheme.primary
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = genreExpanded,
            onExpandedChange = {
                genreExpanded = !genreExpanded
            }
        ) {

            OutlinedTextField(
                value = selectedGenre,
                onValueChange = {},
                readOnly = true,
                label = { Text("Gênero") },

                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = genreExpanded
                    )
                },

                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),

                shape = RoundedCornerShape(18.dp)
            )

            ExposedDropdownMenu(
                expanded = genreExpanded,
                onDismissRequest = {
                    genreExpanded = false
                }
            ) {

                genres.forEach { genre ->

                    DropdownMenuItem(
                        text = {
                            Text(genre)
                        },
                        onClick = {

                            selectedGenre = genre

                            genreExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = yearExpanded,
            onExpandedChange = {
                yearExpanded = !yearExpanded
            }
        ) {

            OutlinedTextField(
                value = selectedYear.toString(),
                onValueChange = {},
                readOnly = true,

                label = {
                    Text("Ano")
                },

                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = yearExpanded
                    )
                },

                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),

                shape = RoundedCornerShape(18.dp)
            )

            ExposedDropdownMenu(
                expanded = yearExpanded,
                onDismissRequest = {
                    yearExpanded = false
                }
            ) {

                years.forEach { year ->

                    DropdownMenuItem(
                        text = {
                            Text(year.toString())
                        },
                        onClick = {

                            selectedYear = year

                            yearExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },

            label = {
                Text("Descrição")
            },

            modifier = Modifier.fillMaxWidth(),

            minLines = 4,

            shape = RoundedCornerShape(18.dp),

            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                focusedLabelColor = MaterialTheme.colorScheme.primary
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {

                if (title.isNotBlank()) {

                    onSave(
                        MovieEntity(
                            title = title,
                            genre = selectedGenre,
                            year = selectedYear,
                            description = description
                        )
                    )
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {

            Text(
                text = "Salvar Filme",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}