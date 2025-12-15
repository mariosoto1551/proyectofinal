package com.example.fitness.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.fitness.model.database.DatabaseProvider
import com.example.fitness.model.entity.ClaseEntity

class ClaseViewModel(application: Application) : AndroidViewModel(application) {
    private val database = DatabaseProvider.getDatabase(application)
    private val claseDao = database.claseDao()

    private val _clases = MutableLiveData<List<ClaseEntity>>()
    val clases: LiveData<List<ClaseEntity>> = _clases

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun cargarClases() {
        try {
            _clases.value = claseDao.obtenerTodas()
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar clases: ${e.message}"
        }
    }

    fun insertarClase(nombre: String, horasPorSesion: Double, precioMensualSugerido: Double) {
        try {
            val clase = ClaseEntity(
                nombre = nombre,
                horasPorSesion = horasPorSesion,
                precioMensualSugerido = precioMensualSugerido
            )
            claseDao.insertarClase(clase)
            cargarClases()
        } catch (e: Exception) {
            _errorMessage.value = "Error al insertar clase: ${e.message}"
        }
    }

    fun actualizarClase(clase: ClaseEntity) {
        try {
            claseDao.actualizarClase(clase)
            cargarClases()
        } catch (e: Exception) {
            _errorMessage.value = "Error al actualizar clase: ${e.message}"
        }
    }

    fun eliminarClase(clase: ClaseEntity) {
        try {
            claseDao.eliminarClase(clase)
            cargarClases()
        } catch (e: Exception) {
            _errorMessage.value = "Error al eliminar clase: ${e.message}"
        }
    }

    fun buscarClasesPorNombre(nombre: String) {
        try {
            _clases.value = claseDao.buscarPorNombre(nombre)
        } catch (e: Exception) {
            _errorMessage.value = "Error al buscar clases: ${e.message}"
        }
    }
}