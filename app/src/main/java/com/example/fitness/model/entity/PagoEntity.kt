package com.example.fitness.model.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "pagos",
    foreignKeys = [
        ForeignKey(
            entity = InscripcionEntity::class,
            parentColumns = ["idInscripcion"],
            childColumns = ["idInscripcion"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["idInscripcion"])
    ]
)
data class PagoEntity(
    @PrimaryKey(autoGenerate = true)
    val idPago: Int = 0,
    val idInscripcion: Int,
    val mes: String,  // Formato: "MM/yyyy"
    val monto: Double
)