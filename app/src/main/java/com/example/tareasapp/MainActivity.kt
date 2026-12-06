package com.example.tareasapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.tareasapp.data.AppDatabase
import com.example.tareasapp.data.Tarea
import com.example.tareasapp.ui.theme.TareasAppTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val baseDatos = AppDatabase.obtenerBaseDatos(this)
        val dao = baseDatos.tareaDao()

        setContent {
            TareasAppTheme {
                var tareas by remember { mutableStateOf(listOf<Tarea>()) }
                var mostrarAgregar by remember { mutableStateOf(false) }
                var tareaEditar by remember { mutableStateOf<Tarea?>(null) }
                var tareaEliminar by remember { mutableStateOf<Tarea?>(null) }
                val alcance = rememberCoroutineScope()

                LaunchedEffect(Unit) {
                    dao.obtenerTodasLasTareas().collect { lista ->
                        tareas = lista
                    }
                }

                if (mostrarAgregar) {
                    DialogoAgregarEditar(
                        alConfirmar = { titulo, descripcion ->
                            alcance.launch {
                                withContext(Dispatchers.IO) {
                                    dao.agregarTarea(Tarea(titulo = titulo, descripcion = descripcion))
                                }
                                mostrarAgregar = false
                                Toast.makeText(this@MainActivity, "Tarea guardada", Toast.LENGTH_SHORT).show()
                            }
                        },
                        alDescartar = { mostrarAgregar = false }
                    )
                }

                tareaEditar?.let { tarea ->
                    DialogoAgregarEditar(
                        tareaEditar = tarea,
                        alConfirmar = { titulo, descripcion ->
                            alcance.launch {
                                withContext(Dispatchers.IO) {
                                    dao.actualizarTarea(tarea.copy(titulo = titulo, descripcion = descripcion))
                                }
                                tareaEditar = null
                                Toast.makeText(this@MainActivity, "Tarea actualizada", Toast.LENGTH_SHORT).show()
                            }
                        },
                        alDescartar = { tareaEditar = null }
                    )
                }

                tareaEliminar?.let { tarea ->
                    DialogoConfirmacion(
                        mensaje = "¿Eliminar esta tarea?",
                        alConfirmar = {
                            alcance.launch {
                                withContext(Dispatchers.IO) {
                                    dao.eliminarTarea(tarea)
                                }
                                tareaEliminar = null
                                Toast.makeText(this@MainActivity, "Tarea eliminada", Toast.LENGTH_SHORT).show()
                            }
                        },
                        alCancelar = { tareaEliminar = null }
                    )
                }

                PantallaPrincipal(
                    tareas = tareas,
                    alAgregar = { mostrarAgregar = true },
                    alEditar = { tareaEditar = it },
                    alEliminar = { tareaEliminar = it },
                    alCambiarEstado = { tarea ->
                        alcance.launch {
                            withContext(Dispatchers.IO) {
                                dao.actualizarTarea(tarea.copy(completada = !tarea.completada))
                            }
                        }
                    }
                )
            }
        }
    }
}
