package com.example.fitness.model.dao

import androidx.room.*
import com.example.fitness.model.entity.EntrenadorEntity

@Dao
interface EntrenadorDao {
    @Insert
    fun insertarEntrenador(entrenador: EntrenadorEntity)

    @Update
    fun actualizarEntrenador(entrenador: EntrenadorEntity)

    @Delete
    fun eliminarEntrenador(entrenador: EntrenadorEntity)

    @Query("SELECT * FROM entrenadores")
    fun obtenerTodos(): List<EntrenadorEntity>

    @Query("SELECT * FROM entrenadores WHERE codigoEntrenador = :codigo")
    fun obtenerPorCodigo(codigo: Int): EntrenadorEntity?

    @Query("SELECT * FROM entrenadores WHERE nombreCompleto LIKE '%' || :nombre || '%'")
    fun buscarPorNombre(nombre: String): List<EntrenadorEntity>
}