
package com.example.tareasapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tareasapp.data.AppDatabase
import com.example.tareasapp.data.Tarea
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TareasViewModel(application: Application) :
    AndroidViewModel(application) {

    private val dao = AppDatabase
        .obtenerBaseDatos(application)
        .tareaDao()

    val tareas = dao.obtenerTodasLasTareas()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Agregar una tarea
    fun agregarTarea(titulo: String, descripcion: String) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.agregarTarea(
                Tarea(
                    titulo = titulo,
                    descripcion = descripcion
                )
            )
        }
    }

    // Actualizar una tarea
    fun actualizarTarea(
        tarea: Tarea,
        titulo: String,
        descripcion: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.actualizarTarea(
                tarea.copy(
                    titulo = titulo,
                    descripcion = descripcion
                )
            )
        }
    }

    // Eliminar una tarea
    fun eliminarTarea(tarea: Tarea) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.eliminarTarea(tarea)
        }
    }

    // Cambiar estado de la tarea
    fun cambiarEstado(tarea: Tarea) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.actualizarTarea(
                tarea.copy(
                    completada = !tarea.completada
                )
            )
        }
    }
}
