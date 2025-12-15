package com.example.fitness.model.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "inscripciones",
    foreignKeys = [
        ForeignKey(
            entity = SocioEntity::class,
            parentColumns = ["codigoSocio"],
            childColumns = ["codigoSocio"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ClaseEntity::class,
            parentColumns = ["idClase"],
            childColumns = ["idClase"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = EntrenadorEntity::class,
            parentColumns = ["codigoEntrenador"],
            childColumns = ["codigoEntrenador"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["codigoSocio"]),
        Index(value = ["idClase"]),
        Index(value = ["codigoEntrenador"])
    ]
)
data class InscripcionEntity(
    @PrimaryKey(autoGenerate = true)
    val idInscripcion: Int = 0,
    val codigoSocio: Int,
    val idClase: Int,
    val codigoEntrenador: Int,
    val fechaInscripcion: String
)