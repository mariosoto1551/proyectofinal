package com.example.fitness.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.fitness.model.database.DatabaseProvider
import com.example.fitness.model.entity.InscripcionEntity

class InscripcionViewModel(application: Application) : AndroidViewModel(application) {
    private val database = DatabaseProvider.getDatabase(application)
    private val inscripcionDao = database.inscripcionDao()

    private val _inscripciones = MutableLiveData<List<InscripcionEntity>>()
    val inscripciones: LiveData<List<InscripcionEntity>> = _inscripciones

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    fun cargarInscripciones() {
        try {
            _inscripciones.value = inscripcionDao.obtenerTodas()
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar inscripciones: ${e.message}"
        }
    }

    fun insertarInscripcion(codigoSocio: Int, idClase: Int, codigoEntrenador: Int, fechaInscripcion: String) {
        try {
            val inscripcion = InscripcionEntity(
                codigoSocio = codigoSocio,
                idClase = idClase,
                codigoEntrenador = codigoEntrenador,
                fechaInscripcion = fechaInscripcion
            )
            inscripcionDao.insertarInscripcion(inscripcion)
            cargarInscripciones()
        } catch (e: Exception) {
            _errorMessage.value = "Error al insertar inscripción: ${e.message}"
        }
    }

    fun actualizarInscripcion(inscripcion: InscripcionEntity) {
        try {
            inscripcionDao.actualizarInscripcion(inscripcion)
            cargarInscripciones()
        } catch (e: Exception) {
            _errorMessage.value = "Error al actualizar inscripción: ${e.message}"
        }
    }

    fun eliminarInscripcion(inscripcion: InscripcionEntity) {
        try {
            inscripcionDao.eliminarInscripcion(inscripcion)
            cargarInscripciones()
        } catch (e: Exception) {
            _errorMessage.value = "Error al eliminar inscripción: ${e.message}"
        }
    }

    fun cargarInscripcionesPorSocio(codigoSocio: Int) {
        try {
            _inscripciones.value = inscripcionDao.obtenerPorSocio(codigoSocio)
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar inscripciones del socio: ${e.message}"
        }
    }

    fun cargarInscripcionesPorClase(idClase: Int) {
        try {
            _inscripciones.value = inscripcionDao.obtenerPorClase(idClase)
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar inscripciones de la clase: ${e.message}"
        }
    }

    fun buscarInscripcionesPorSocio(nombreSocio: String) {
        try {
            _inscripciones.value = inscripcionDao.buscarPorNombreSocio(nombreSocio)
        } catch (e: Exception) {
            _errorMessage.value = "Error al buscar inscripciones: ${e.message}"
        }
    }
}