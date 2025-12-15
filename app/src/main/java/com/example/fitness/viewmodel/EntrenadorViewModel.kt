package com.example.fitness.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.fitness.model.database.DatabaseProvider
import com.example.fitness.model.entity.EntrenadorEntity

class EntrenadorViewModel(application: Application) : AndroidViewModel(application) {
    private val database = DatabaseProvider.getDatabase(application)
    private val entrenadorDao = database.entrenadorDao()

    private val _entrenadores = MutableLiveData<List<EntrenadorEntity>>()
    val entrenadores: LiveData<List<EntrenadorEntity>> = _entrenadores

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun cargarEntrenadores() {
        try {
            _entrenadores.value = entrenadorDao.obtenerTodos()
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar entrenadores: ${e.message}"
        }
    }

    fun insertarEntrenador(nombreCompleto: String, celular: String, especialidades: String) {
        try {
            val entrenador = EntrenadorEntity(
                nombreCompleto = nombreCompleto,
                celular = celular,
                especialidades = especialidades
            )
            entrenadorDao.insertarEntrenador(entrenador)
            cargarEntrenadores()
        } catch (e: Exception) {
            _errorMessage.value = "Error al insertar entrenador: ${e.message}"
        }
    }

    fun actualizarEntrenador(entrenador: EntrenadorEntity) {
        try {
            entrenadorDao.actualizarEntrenador(entrenador)
            cargarEntrenadores()
        } catch (e: Exception) {
            _errorMessage.value = "Error al actualizar entrenador: ${e.message}"
        }
    }

    fun eliminarEntrenador(entrenador: EntrenadorEntity) {
        try {
            entrenadorDao.eliminarEntrenador(entrenador)
            cargarEntrenadores()
        } catch (e: Exception) {
            _errorMessage.value = "Error al eliminar entrenador: ${e.message}"
        }
    }

    fun buscarEntrenadoresPorNombre(nombre: String) {
        try {
            _entrenadores.value = entrenadorDao.buscarPorNombre(nombre)
        } catch (e: Exception) {
            _errorMessage.value = "Error al buscar entrenadores: ${e.message}"
        }
    }
}