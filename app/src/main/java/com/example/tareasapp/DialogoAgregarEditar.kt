package com.example.tareasapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tareasapp.data.Tarea

@Composable
fun DialogoAgregarEditar(
    tareaEditar: Tarea? = null,
    alConfirmar: (String, String) -> Unit,
    alDescartar: () -> Unit
) {
    var titulo by remember { mutableStateOf(tareaEditar?.titulo ?: "") }
    var descripcion by remember { mutableStateOf(tareaEditar?.descripcion ?: "") }

    AlertDialog(
        onDismissRequest = alDescartar,
        title = { Text(if (tareaEditar != null) "Editar Tarea" else "Nueva Tarea") },
        text = {
            Column {
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { titulo = it },
                    label = { Text("Título") },
                    modifier = Modifier.fillMaxWidth()
                )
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
                    if (titulo.isNotBlank()) {
                        alConfirmar(titulo, descripcion)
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
