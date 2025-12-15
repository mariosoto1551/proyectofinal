package com.example.fitness.model.dao

import androidx.room.*
import com.example.fitness.model.entity.InscripcionEntity

@Dao
interface InscripcionDao {
    @Insert
    fun insertarInscripcion(inscripcion: InscripcionEntity)

    @Update
    fun actualizarInscripcion(inscripcion: InscripcionEntity)

    @Delete
    fun eliminarInscripcion(inscripcion: InscripcionEntity)

    @Query("SELECT * FROM inscripciones")
    fun obtenerTodas(): List<InscripcionEntity>

    @Query("SELECT * FROM inscripciones WHERE idInscripcion = :id")
    fun obtenerPorId(id: Int): InscripcionEntity?

    @Query("SELECT * FROM inscripciones WHERE codigoSocio = :codigoSocio")
    fun obtenerPorSocio(codigoSocio: Int): List<InscripcionEntity>

    @Query("SELECT * FROM inscripciones WHERE idClase = :idClase")
    fun obtenerPorClase(idClase: Int): List<InscripcionEntity>

    @Query("SELECT * FROM inscripciones WHERE codigoEntrenador = :codigoEntrenador")
    fun obtenerPorEntrenador(codigoEntrenador: Int): List<InscripcionEntity>

    @Query("""
        SELECT i.* 
        FROM inscripciones i 
        INNER JOIN socios s ON i.codigoSocio = s.codigoSocio 
        WHERE s.nombreCompleto LIKE '%' || :nombreSocio || '%'
    """)
    fun buscarPorNombreSocio(nombreSocio: String): List<InscripcionEntity>
}