
package com.example.tareasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.tareasapp.data.Tarea
import com.example.tareasapp.ui.theme.TareasAppTheme
import com.example.tareasapp.viewmodel.TareasViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            TareasAppTheme {

                val viewModel: TareasViewModel = viewModel()
                val tareas by viewModel.tareas.collectAsStateWithLifecycle()

                var pantallaActual by remember {
                    mutableStateOf("inicio")
                }

                var mostrarAgregar by remember {
                    mutableStateOf(false)
                }

                var tareaEditar by remember {
                    mutableStateOf<Tarea?>(null)
                }

                var tareaEliminar by remember {
                    mutableStateOf<Tarea?>(null)
                }

                // Navegación entre pantallas
                if (pantallaActual == "inicio") {

                    PantallaInicio(
                        alVerTareas = {
                            pantallaActual = "tareas"
                        }
                    )

                } else {

                    PantallaPrincipal(
                        tareas = tareas,

                        alAgregar = {
                            mostrarAgregar = true
                        },

                        alEditar = {
                            tareaEditar = it
                        },

                        alEliminar = {
                            tareaEliminar = it
                        },

                        alCambiarEstado = {
                            viewModel.cambiarEstado(it)
                        },

                        alVolverInicio = {
                            pantallaActual = "inicio"
                        }
                    )
                }

                // Diálogo para agregar
                if (mostrarAgregar) {
                    DialogoAgregarEditar(
                        alConfirmar = { titulo, descripcion ->
                            viewModel.agregarTarea(titulo, descripcion)
                            mostrarAgregar = false
                        },
                        alDescartar = {
                            mostrarAgregar = false
                        }
                    )
                }

                // Diálogo para editar
                tareaEditar?.let { tarea ->
                    DialogoAgregarEditar(
                        tareaEditar = tarea,
                        alConfirmar = { titulo, descripcion ->
                            viewModel.actualizarTarea(
                                tarea,
                                titulo,
                                descripcion
                            )
                            tareaEditar = null
                        },
                        alDescartar = {
                            tareaEditar = null
                        }
                    )
                }

                // Diálogo para eliminar
                tareaEliminar?.let { tarea ->
                    DialogoConfirmacion(
                        mensaje = "¿Eliminar esta tarea?",
                        alConfirmar = {
                            viewModel.eliminarTarea(tarea)
                            tareaEliminar = null
                        },
                        alCancelar = {
                            tareaEliminar = null
                        }
                    )
                }
            }
        }
    }
}
