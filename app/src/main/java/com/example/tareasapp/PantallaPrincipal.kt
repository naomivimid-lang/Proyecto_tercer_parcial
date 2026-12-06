package com.example.tareasapp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.tareasapp.data.Tarea

@Composable
fun PantallaPrincipal(
    tareas: List<Tarea>,
    alAgregar: () -> Unit,
    alEditar: (Tarea) -> Unit,
    alEliminar: (Tarea) -> Unit,
    alCambiarEstado: (Tarea) -> Unit
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = alAgregar) {
                Text("+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Mis Tareas",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(16.dp))

            if (tareas.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No hay tareas. Presiona + para agregar una.")
                }
            } else {
                LazyColumn {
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
fun TarjetaTarea(
    tarea: Tarea,
    alEditar: () -> Unit,
    alEliminar: () -> Unit,
    alCambiarEstado: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { alCambiarEstado() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = tarea.titulo,
                style = if (tarea.completada)
                    MaterialTheme.typography.bodyLarge.copy(textDecoration = TextDecoration.LineThrough)
                else
                    MaterialTheme.typography.bodyLarge
            )
            Text(
                text = tarea.descripcion,
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                TextButton(onClick = alEditar) {
                    Text("Editar")
                }
                TextButton(onClick = alEliminar) {
                    Text("Eliminar")
                }
            }
        }
    }
}
