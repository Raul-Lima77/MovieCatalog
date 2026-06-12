package com.example.moviecatalog.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MovieColorScheme = darkColorScheme(

    primary = Primary,

    secondary = Secondary,

    background = BackgroundDark,

    surface = SurfaceDark

)

@Composable
fun MovieCatalogTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = MovieColorScheme,
        typography = Typography,
        content = content
    )
}