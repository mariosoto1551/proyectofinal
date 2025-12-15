package com.example.fitness.model.dao

import androidx.room.*
import com.example.fitness.model.entity.ClaseEntity

@Dao
interface ClaseDao {
    @Insert
    fun insertarClase(clase: ClaseEntity)

    @Update
    fun actualizarClase(clase: ClaseEntity)

    @Delete
    fun eliminarClase(clase: ClaseEntity)

    @Query("SELECT * FROM clases")
    fun obtenerTodas(): List<ClaseEntity>

    @Query("SELECT * FROM clases WHERE idClase = :id")
    fun obtenerPorId(id: Int): ClaseEntity?

    @Query("SELECT * FROM clases WHERE nombre LIKE '%' || :nombre || '%'")
    fun buscarPorNombre(nombre: String): List<ClaseEntity>

}