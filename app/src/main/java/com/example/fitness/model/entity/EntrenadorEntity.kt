package com.example.fitness.model.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "entrenadores")
data class EntrenadorEntity(
    @PrimaryKey(autoGenerate = true)
    val codigoEntrenador: Int = 0,
    val nombreCompleto: String,
    val celular: String,
    val especialidades: String
)