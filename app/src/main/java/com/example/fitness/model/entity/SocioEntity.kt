package com.example.fitness.model.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "socios")
data class SocioEntity(
    @PrimaryKey(autoGenerate = true)
    val codigoSocio: Int = 0,
    val nombreCompleto: String,
    val ci: String,
    val celular: String,
    val activo: Boolean = true
)