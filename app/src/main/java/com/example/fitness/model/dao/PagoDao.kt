package com.example.fitness.model.dao

import androidx.room.*
import com.example.fitness.model.entity.PagoEntity

@Dao
interface PagoDao {
    @Insert
    fun insertarPago(pago: PagoEntity)

    @Update
    fun actualizarPago(pago: PagoEntity)

    @Delete
    fun eliminarPago(pago: PagoEntity)

    @Query("SELECT * FROM pagos")
    fun obtenerTodos(): List<PagoEntity>

    @Query("SELECT * FROM pagos WHERE idPago = :id")
    fun obtenerPorId(id: Int): PagoEntity?

    @Query("SELECT * FROM pagos WHERE idInscripcion = :idInscripcion")
    fun obtenerPorInscripcion(idInscripcion: Int): List<PagoEntity>

    @Query("SELECT * FROM pagos WHERE mes = :mes")
    fun obtenerPorMes(mes: String): List<PagoEntity>

    @Query("SELECT SUM(monto) FROM pagos WHERE idInscripcion = :idInscripcion")
    fun obtenerTotalPagado(idInscripcion: Int): Double?
}