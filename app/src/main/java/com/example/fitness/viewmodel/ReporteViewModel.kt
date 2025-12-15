package com.example.fitness.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.fitness.model.database.DatabaseProvider
import com.example.fitness.model.entity.*

class ReporteViewModel(application: Application) : AndroidViewModel(application) {
    private val database = DatabaseProvider.getDatabase(application)

    // LiveData para cada tipo de reporte
    private val _sociosReporte = MutableLiveData<List<SocioEntity>>()
    val sociosReporte: LiveData<List<SocioEntity>> = _sociosReporte

    private val _clasesReporte = MutableLiveData<List<ClaseEntity>>()
    val clasesReporte: LiveData<List<ClaseEntity>> = _clasesReporte

    private val _entrenadoresReporte = MutableLiveData<List<EntrenadorEntity>>()
    val entrenadoresReporte: LiveData<List<EntrenadorEntity>> = _entrenadoresReporte

    private val _inscripcionesReporte = MutableLiveData<List<InscripcionEntity>>()
    val inscripcionesReporte: LiveData<List<InscripcionEntity>> = _inscripcionesReporte

    private val _pagosReporte = MutableLiveData<List<PagoEntity>>()
    val pagosReporte: LiveData<List<PagoEntity>> = _pagosReporte

    private val _totalPagado = MutableLiveData<Map<Int, Double>>()
    val totalPagado: LiveData<Map<Int, Double>> = _totalPagado

    private val _inscripcionesConDetalles = MutableLiveData<List<InscripcionConDetalles>>()
    val inscripcionesConDetalles: LiveData<List<InscripcionConDetalles>> = _inscripcionesConDetalles

    private val _pagosConDetalles = MutableLiveData<List<PagoConDetalles>>()
    val pagosConDetalles: LiveData<List<PagoConDetalles>> = _pagosConDetalles

    private val _estadisticas = MutableLiveData<Estadisticas>()
    val estadisticas: LiveData<Estadisticas> = _estadisticas

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    // Clases de datos para reportes combinados
    data class InscripcionConDetalles(
        val inscripcion: InscripcionEntity,
        val socio: SocioEntity?,
        val clase: ClaseEntity?,
        val entrenador: EntrenadorEntity?
    )

    data class PagoConDetalles(
        val pago: PagoEntity,
        val inscripcion: InscripcionEntity?,
        val socio: SocioEntity?,
        val clase: ClaseEntity?
    )

    data class Estadisticas(
        val totalSocios: Int = 0,
        val sociosActivos: Int = 0,
        val totalClases: Int = 0,
        val totalEntrenadores: Int = 0,
        val totalInscripciones: Int = 0,
        val totalPagos: Int = 0,
        val ingresoTotal: Double = 0.0,
        val promedioPago: Double = 0.0
    )

    init {
        cargarEstadisticas()
    }

    fun cargarReporteSocios(soloActivos: Boolean = false) {
        try {
            val socios = if (soloActivos) {
                database.socioDao().obtenerActivos()
            } else {
                database.socioDao().obtenerTodos()
            }
            _sociosReporte.value = socios
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar reporte de socios: ${e.message}"
        }
    }

    fun cargarReporteClases() {
        try {
            val clases = database.claseDao().obtenerTodas()
            _clasesReporte.value = clases
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar reporte de clases: ${e.message}"
        }
    }

    fun cargarReporteEntrenadores(){
        try{
            val entrenadores = database.entrenadorDao().obtenerTodos()
            _entrenadoresReporte.value = entrenadores
        } catch (e: Exception){
            _errorMessage.value = "Error al cargar reporte de entrenadores: ${e.message}"
        }
    }

    fun cargarReporteInscripciones() {
        try {
            // 1. Obtener inscripciones
            val inscripciones = database.inscripcionDao().obtenerTodas()
            _inscripcionesReporte.value = inscripciones

            // 2. Estructuras auxiliares
            val inscripcionesConDetalles = mutableListOf<InscripcionConDetalles>()
            val mapaTotales = mutableMapOf<Int, Double>()

            // 3. Construir detalles y calcular totales
            for (inscripcion in inscripciones) {

                val socio = database.socioDao()
                    .obtenerPorCodigo(inscripcion.codigoSocio)

                val clase = database.claseDao()
                    .obtenerPorId(inscripcion.idClase)

                val entrenador = database.entrenadorDao()
                    .obtenerPorCodigo(inscripcion.codigoEntrenador)

                // 🔹 Total pagado por inscripción (una sola vez)
                val totalPagado = database.pagoDao()
                    .obtenerTotalPagado(inscripcion.idInscripcion) ?: 0.0

                // Guardar en el mapa
                mapaTotales[inscripcion.idInscripcion] = totalPagado

                // Guardar detalle combinado
                inscripcionesConDetalles.add(
                    InscripcionConDetalles(
                        inscripcion = inscripcion,
                        socio = socio,
                        clase = clase,
                        entrenador = entrenador
                    )
                )
            }

            // 4. Publicar resultados
            _inscripcionesConDetalles.value = inscripcionesConDetalles
            _totalPagado.value = mapaTotales

        } catch (e: Exception) {
            _errorMessage.value =
                "Error al cargar reporte de inscripciones: ${e.message}"
        }
    }


    fun cargarReporteInscripcionesPorSocio(socioId: Int? = null) {
        try {
            val inscripciones = if (socioId != null) {
                database.inscripcionDao().obtenerPorSocio(socioId)
            } else {
                database.inscripcionDao().obtenerTodas()
            }

            val inscripcionesConDetalles = mutableListOf<InscripcionConDetalles>()

            for (inscripcion in inscripciones) {
                val socio = database.socioDao().obtenerPorCodigo(inscripcion.codigoSocio)
                val clase = database.claseDao().obtenerPorId(inscripcion.idClase)
                val entrenador = database.entrenadorDao().obtenerPorCodigo(inscripcion.codigoEntrenador)

                inscripcionesConDetalles.add(
                    InscripcionConDetalles(inscripcion, socio, clase, entrenador)
                )
            }

            _inscripcionesConDetalles.value = inscripcionesConDetalles
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar inscripciones por socio: ${e.message}"
        }
    }

    fun cargarReportePagos() {
        try {
            val pagos = database.pagoDao().obtenerTodos()
            _pagosReporte.value = pagos

            // Cargar detalles combinados
            val pagosConDetalles = mutableListOf<PagoConDetalles>()

            for (pago in pagos) {
                println(pagos.size)
                val inscripcion = database.inscripcionDao().obtenerPorId(pago.idInscripcion)
                val socio = inscripcion?.let {
                    database.socioDao().obtenerPorCodigo(it.codigoSocio)
                }
                val clase = inscripcion?.let {
                    database.claseDao().obtenerPorId(it.idClase)
                }

                pagosConDetalles.add(
                    PagoConDetalles(pago, inscripcion, socio, clase)
                )
            }

            _pagosConDetalles.value = pagosConDetalles
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar reporte de pagos: ${e.message}"
        }
    }

    fun cargarReportePagosPorMes(mes: String? = null) {
        try {
            val pagos = if (mes != null) {
                database.pagoDao().obtenerPorMes(mes)
            } else {
                database.pagoDao().obtenerTodos()
            }

            val pagosConDetalles = mutableListOf<PagoConDetalles>()

            for (pago in pagos) {
                val inscripcion = database.inscripcionDao().obtenerPorId(pago.idInscripcion)
                val socio = inscripcion?.let {
                    database.socioDao().obtenerPorCodigo(it.codigoSocio)
                }
                val clase = inscripcion?.let {
                    database.claseDao().obtenerPorId(it.idClase)
                }

                pagosConDetalles.add(
                    PagoConDetalles(pago, inscripcion, socio, clase)
                )
            }

            _pagosConDetalles.value = pagosConDetalles
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar pagos por mes: ${e.message}"
        }
    }

    fun cargarReportePagosPorSocio(socioId: Int? = null) {
        try {
            val inscripciones = if (socioId != null) {
                database.inscripcionDao().obtenerPorSocio(socioId)
            } else {
                database.inscripcionDao().obtenerTodas()
            }

            val pagosConDetalles = mutableListOf<PagoConDetalles>()

            for (inscripcion in inscripciones) {
                val pagos = database.pagoDao().obtenerPorInscripcion(inscripcion.idInscripcion)
                val socio = database.socioDao().obtenerPorCodigo(inscripcion.codigoSocio)
                val clase = database.claseDao().obtenerPorId(inscripcion.idClase)

                for (pago in pagos) {
                    pagosConDetalles.add(
                        PagoConDetalles(pago, inscripcion, socio, clase)
                    )
                }
            }

            _pagosConDetalles.value = pagosConDetalles
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar pagos por socio: ${e.message}"
        }
    }

    fun obtenerMontoPorInscricpion(idInscripcion: Int): Double {
        return database.pagoDao().obtenerTotalPagado(idInscripcion) ?: 0.0
    }

    private fun cargarEstadisticas() {
        try {
            val totalSocios = database.socioDao().obtenerTodos().size
            val sociosActivos = database.socioDao().obtenerActivos().size
            val totalClases = database.claseDao().obtenerTodas().size
            val totalEntrenadores = database.entrenadorDao().obtenerTodos().size
            val totalInscripciones = database.inscripcionDao().obtenerTodas().size
            val totalPagos = database.pagoDao().obtenerTodos().size

            val pagos = database.pagoDao().obtenerTodos()
            val ingresoTotal = pagos.sumOf { it.monto }
            val promedioPago = if (totalPagos > 0) ingresoTotal / totalPagos else 0.0

            _estadisticas.value = Estadisticas(
                totalSocios = totalSocios,
                sociosActivos = sociosActivos,
                totalClases = totalClases,
                totalEntrenadores = totalEntrenadores,
                totalInscripciones = totalInscripciones,
                totalPagos = totalPagos,
                ingresoTotal = ingresoTotal,
                promedioPago = promedioPago
            )
        } catch (e: Exception) {
            _errorMessage.value = "Error al cargar estadísticas: ${e.message}"
        }
    }

    fun buscarSocioPorNombre(nombre: String) {
        try {
            val socios = database.socioDao().obtenerTodos()
                .filter { it.nombreCompleto.contains(nombre, ignoreCase = true) }
            _sociosReporte.value = socios
        } catch (e: Exception) {
            _errorMessage.value = "Error al buscar socio: ${e.message}"
        }
    }

    fun buscarClasePorNombre(nombre: String) {
        try {
            val clases = database.claseDao().buscarPorNombre(nombre)
            _clasesReporte.value = clases
        } catch (e: Exception) {
            _errorMessage.value = "Error al buscar clase: ${e.message}"
        }
    }
}