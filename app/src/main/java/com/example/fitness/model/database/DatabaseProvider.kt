package com.example.fitness.model.database

import android.content.Context
import androidx.room.Room

object DatabaseProvider {
    @Volatile
    private var INSTANCE: AppDatabase? = null

    fun getDatabase(context: Context): AppDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,  // ¡Usar applicationContext!
                AppDatabase::class.java,
                "fitness_database"
            )
                .allowMainThreadQueries()  // IMPORTANTE: Para pruebas sin corrutinas
                .fallbackToDestructiveMigration()  // IMPORTANTE: Si hay error en migración
                .build()
            INSTANCE = instance
            instance
        }
    }
}