package com.example.tareasapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TareaDao {

    //  Devuelve una lista de Tarea
    @Query("SELECT * FROM tareas ORDER BY id DESC")
    fun obtenerTodasLasTareas(): Flow<List<Tarea>>

    //  Devuelve el id (Long) de la tarea recién insertada
    @Insert
    suspend fun agregarTarea(tarea: Tarea): Long

    //  Devuelve Unit = no regresa nada
    @Update
    suspend fun actualizarTarea(tarea: Tarea): Unit

    //  Devuelve Unit = no regresa nada
    @Delete
    suspend fun eliminarTarea(tarea: Tarea): Unit
}

