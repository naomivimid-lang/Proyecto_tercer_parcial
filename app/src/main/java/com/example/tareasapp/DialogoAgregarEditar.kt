package com.example.tareasapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.tareasapp.data.Tarea

@Composable
fun DialogoAgregarEditar(
    tareaEditar: Tarea? = null,
    alConfirmar: (String, String) -> Unit,
    alDescartar: () -> Unit
) {
    var titulo by remember {
        mutableStateOf(tareaEditar?.titulo ?: "")
    }

    var descripcion by remember {
        mutableStateOf(tareaEditar?.descripcion ?: "")
    }

    var mostrarError by remember {
        mutableStateOf(false)
    }

    AlertDialog(
        onDismissRequest = alDescartar,
        title = {
            Text(
                if (tareaEditar != null) "Editar tarea"
                else "Nueva tarea"
            )
        },
        text = {
            Column {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = {
                        titulo = it
                        if (it.isNotBlank()) {
                            mostrarError = false
                        }
                    },
                    label = { Text("Título") },
                    isError = mostrarError,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                if (mostrarError) {
                    Text(
                        text = "El título es obligatorio.",
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(
                            start = 8.dp,
                            top = 4.dp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = descripcion,
                    onValueChange = { descripcion = it },
                    label = { Text("Descripción") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (titulo.isBlank()) {
                        mostrarError = true
                    } else {
                        alConfirmar(
                            titulo.trim(),
                            descripcion.trim()
                        )
                    }
                }
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = alDescartar) {
                Text("Cancelar")
            }
        }
    )
}