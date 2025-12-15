package com.example.fitness.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.fitness.model.database.DatabaseProvider
import com.example.fitness.model.entity.SocioEntity

class SocioViewModel(application: Application) : AndroidViewModel(application) {
    // Inicializar la base de datos con el contexto de la aplicación
    private val database = DatabaseProvider.getDatabase(application)
    private val socioDao = database.socioDao()

    private val _socios = MutableLiveData<List<SocioEntity>>()
    val socios: LiveData<List<SocioEntity>> = _socios

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    init {
        // Cargar datos al crear el ViewModel
        cargarSocios()
    }

    fun cargarSocios() {
        try {
            val lista = socioDao.obtenerTodos()
            _socios.value = lista
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar socios: ${e.message}"
        }
    }

    fun cargarSociosActivos() {
        try {
            val lista = socioDao.obtenerActivos()
            _socios.value = lista
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar socios activos: ${e.message}"
        }
    }

    fun insertarSocio(nombreCompleto: String, ci: String, celular: String, activo: Boolean = true) {
        try {
            val socio = SocioEntity(
                nombreCompleto = nombreCompleto,
                ci = ci,
                celular = celular,
                activo = activo
            )
            socioDao.insertarSocio(socio)
            cargarSocios() // Recargar después de insertar
        } catch (e: Exception) {
            _errorMessage.value = "Error al insertar socio: ${e.message}"
        }
    }

    fun actualizarSocio(socio: SocioEntity) {
        try {
            socioDao.actualizarSocio(socio)
            cargarSocios()
        } catch (e: Exception) {
            _errorMessage.value = "Error al actualizar socio: ${e.message}"
        }
    }

    fun eliminarSocio(socio: SocioEntity) {
        try {
            socioDao.eliminarSocio(socio)
            cargarSocios()
        } catch (e: Exception) {
            _errorMessage.value = "Error al eliminar socio: ${e.message}"
        }
    }

    fun buscarSociosPorCI(ci: String) {
        try {
            val lista = socioDao.buscarPorCI(ci)
            _socios.value = lista
        } catch (e: Exception) {
            _errorMessage.value = "Error al buscar socios: ${e.message}"
        }
    }
}