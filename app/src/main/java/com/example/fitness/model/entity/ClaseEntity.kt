package com.example.fitness.model.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clases")
data class ClaseEntity(
    @PrimaryKey(autoGenerate = true)
    val idClase: Int = 0,
    val nombre: String,
    val horasPorSesion: Double,
    val precioMensualSugerido: Double
)