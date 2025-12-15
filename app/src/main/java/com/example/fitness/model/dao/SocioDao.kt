package com.example.fitness.model.dao

import androidx.room.*
import com.example.fitness.model.entity.SocioEntity

@Dao
interface SocioDao {
    @Insert
    fun insertarSocio(socio: SocioEntity)

    @Update
    fun actualizarSocio(socio: SocioEntity)

    @Delete
    fun eliminarSocio(socio: SocioEntity)

    @Query("SELECT * FROM socios")
    fun obtenerTodos(): List<SocioEntity>

    @Query("SELECT * FROM socios WHERE codigoSocio = :codigo")
    fun obtenerPorCodigo(codigo: Int): SocioEntity?

    @Query("SELECT * FROM socios WHERE activo = 1")
    fun obtenerActivos(): List<SocioEntity>

    @Query("SELECT * FROM socios WHERE ci LIKE '%' || :ci || '%'")
    fun buscarPorCI(ci: String): List<SocioEntity>
}