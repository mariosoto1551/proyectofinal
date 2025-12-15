package com.example.fitness.model.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.fitness.model.dao.*
import com.example.fitness.model.entity.*

@Database(
    entities = [
        SocioEntity::class,
        ClaseEntity::class,
        EntrenadorEntity::class,
        InscripcionEntity::class,
        PagoEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun socioDao(): SocioDao
    abstract fun claseDao(): ClaseDao
    abstract fun entrenadorDao(): EntrenadorDao
    abstract fun inscripcionDao(): InscripcionDao
    abstract fun pagoDao(): PagoDao
}