
package com.example.tareasapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.tareasapp.data.Tarea
import com.example.tareasapp.ui.theme.*

@Composable
fun PantallaPrincipal(
    tareas: List<Tarea>,
    alAgregar: () -> Unit,
    alEditar: (Tarea) -> Unit,
    alEliminar: (Tarea) -> Unit,
    alCambiarEstado: (Tarea) -> Unit,
    alVolverInicio: () -> Unit
) {
    val completadas = tareas.count { it.completada }
    val pendientes = tareas.size - completadas

    Scaffold(
        containerColor = FondoApp,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = alAgregar,
                containerColor = AzulPrincipal,
                contentColor = Blanco,
                shape = RoundedCornerShape(18.dp),
                text = {
                    Text(
                        "Nueva tarea",
                        fontWeight = FontWeight.Bold
                    )
                },
                icon = {
                    Text(
                        "+",
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {

            // Botón para regresar al inicio
            TextButton(
                onClick = alVolverInicio
            ) {
                Text(
                    text = "← Volver al inicio",
                    color = AzulPrincipal,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "ORGANIZA TU DÍA",
                color = Turquesa,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Mis tareas",
                color = TextoPrincipal,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Mantén todo bajo control.",
                color = TextoSecundario,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                TarjetaResumen(
                    titulo = "Pendientes",
                    cantidad = pendientes,
                    color = AzulPrincipal,
                    modifier = Modifier.weight(1f)
                )

                TarjetaResumen(
                    titulo = "Completadas",
                    cantidad = completadas,
                    color = VerdeCompletada,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Mi lista",
                color = TextoPrincipal,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (tareas.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "✓",
                            color = Turquesa,
                            style = MaterialTheme.typography.displayLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "¡Todo está listo!",
                            color = TextoPrincipal,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Agrega una tarea para comenzar.",
                            color = TextoSecundario
                        )
                    }
                }

            } else {

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 90.dp)
                ) {
                    items(tareas) { tarea ->

                        TarjetaTarea(
                            tarea = tarea,
                            alEditar = { alEditar(tarea) },
                            alEliminar = { alEliminar(tarea) },
                            alCambiarEstado = { alCambiarEstado(tarea) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TarjetaResumen(
    titulo: String,
    cantidad: Int,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Blanco
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = titulo,
                color = TextoSecundario,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = cantidad.toString(),
                color = color,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TarjetaTarea(
    tarea: Tarea,
    alEditar: () -> Unit,
    alEliminar: () -> Unit,
    alCambiarEstado: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Blanco
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Checkbox(
                    checked = tarea.completada,
                    onCheckedChange = {
                        alCambiarEstado()
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = VerdeCompletada,
                        uncheckedColor = AzulPrincipal
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = tarea.titulo,
                        color = TextoPrincipal,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleMedium,
                        textDecoration = if (tarea.completada)
                            TextDecoration.LineThrough
                        else
                            TextDecoration.None
                    )

                    if (tarea.descripcion.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = tarea.descripcion,
                            color = TextoSecundario,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {

                TextButton(
                    onClick = alEditar
                ) {
                    Text(
                        "Editar",
                        color = AzulPrincipal,
                        fontWeight = FontWeight.Bold
                    )
                }

                TextButton(
                    onClick = alEliminar
                ) {
                    Text(
                        "Eliminar",
                        color = RojoEliminar,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
