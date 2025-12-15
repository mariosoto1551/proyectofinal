package com.example.fitness.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.fitness.model.database.DatabaseProvider
import com.example.fitness.model.entity.InscripcionEntity
import com.example.fitness.model.entity.PagoEntity

class PagoViewModel(application: Application) : AndroidViewModel(application) {
    private val database = DatabaseProvider.getDatabase(application)
    private val pagoDao = database.pagoDao()
    private val inscripcionDao = database.inscripcionDao()

    private val _pagos = MutableLiveData<List<PagoEntity>>()
    val pagos: LiveData<List<PagoEntity>> = _pagos

    private val _inscripciones = MutableLiveData<List<InscripcionEntity>>()
    val inscripciones: LiveData<List<InscripcionEntity>> = _inscripciones

    private val _totalPagado = MutableLiveData<Double>()
    val totalPagado: LiveData<Double> = _totalPagado

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    private val _successMessage = MutableLiveData<String>()  // Nuevo: mensaje de éxito
    val successMessage: LiveData<String> = _successMessage

    init {
        cargarDatosIniciales()
    }

    private fun cargarDatosIniciales() {
        cargarPagos()
        cargarInscripciones()
    }

    fun cargarInscripciones() {
        try {
            val lista = inscripcionDao.obtenerTodas()
            _inscripciones.value = lista
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar inscripciones: ${e.message}"
        }
    }

    fun cargarPagos() {
        try {
            _pagos.value = pagoDao.obtenerTodos()
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar pagos: ${e.message}"
        }
    }

    fun insertarPago(idInscripcion: Int, mes: String, monto: Double): Boolean {
        return try {
            // Validar datos básicos
            if (mes.isBlank()) {
                _errorMessage.value = "El mes no puede estar vacío"
                return false
            }

            if (monto <= 0) {
                _errorMessage.value = "El monto debe ser mayor a 0"
                return false
            }

            // Validar formato de mes (MM/YYYY)
            if (!mes.matches(Regex("\\d{2}/\\d{4}"))) {
                _errorMessage.value = "Formato de mes inválido. Use MM/YYYY (ej: 12/2024)"
                return false
            }

            val pago = PagoEntity(
                idInscripcion = idInscripcion,
                mes = mes,
                monto = monto
            )
            pagoDao.insertarPago(pago)

            // Recargar datos
            cargarPagos()
            cargarTotalPagado(idInscripcion)

            // Mensaje de éxito
            _successMessage.value = "Pago registrado exitosamente"
            true
        } catch (e: Exception) {
            _errorMessage.value = "Error al insertar pago: ${e.message}"
            false
        }
    }

    fun actualizarPago(pago: PagoEntity) {
        try {
            pagoDao.actualizarPago(pago)
            cargarPagos()
            cargarTotalPagado(pago.idInscripcion)
            _successMessage.value = "Pago actualizado exitosamente"
        } catch (e: Exception) {
            _errorMessage.value = "Error al actualizar pago: ${e.message}"
        }
    }

    fun eliminarPago(pago: PagoEntity) {
        try {
            pagoDao.eliminarPago(pago)
            cargarPagos()
            cargarTotalPagado(pago.idInscripcion)
            _successMessage.value = "Pago eliminado exitosamente"
        } catch (e: Exception) {
            _errorMessage.value = "Error al eliminar pago: ${e.message}"
        }
    }

    fun cargarPagosPorInscripcion(idInscripcion: Int) {
        try {
            _pagos.value = pagoDao.obtenerPorInscripcion(idInscripcion)
            cargarTotalPagado(idInscripcion)
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar pagos de la inscripción: ${e.message}"
        }
    }

    fun cargarPagosPorMes(mes: String) {
        try {
            _pagos.value = pagoDao.obtenerPorMes(mes)
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar pagos del mes: ${e.message}"
        }
    }

    fun cargarTotalPagado(idInscripcion: Int) {
        try {
            _totalPagado.value = pagoDao.obtenerTotalPagado(idInscripcion) ?: 0.0
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar total pagado: ${e.message}"
        }
    }

    // Nuevo método para limpiar mensajes
    fun limpiarMensajes() {
        _errorMessage.value = ""
        _successMessage.value = ""
    }
}