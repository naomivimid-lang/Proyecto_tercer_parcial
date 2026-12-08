package com.example.tareasapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ColoresApp = lightColorScheme(
    primary = AzulPrincipal,
    onPrimary = Blanco,

    secondary = Turquesa,
    onSecondary = Blanco,

    tertiary = VerdeCompletada,
    onTertiary = Blanco,

    background = FondoApp,
    onBackground = TextoPrincipal,

    surface = Blanco,
    onSurface = TextoPrincipal,

    error = RojoEliminar,
    onError = Blanco
)

@Composable
fun TareasAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColoresApp,
        typography = Typography,
        content = content
    )
}