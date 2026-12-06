package com.example.tareasapp

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun DialogoConfirmacion(
    mensaje: String,
    alConfirmar: () -> Unit,
    alCancelar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = alCancelar,
        title = { Text("Confirmar") },
        text = { Text(mensaje) },
        confirmButton = {
            TextButton(onClick = alConfirmar) {
                Text("Eliminar")
            }
        },
        dismissButton = {
            TextButton(onClick = alCancelar) {
                Text("Cancelar")
            }
        }
    )
}
