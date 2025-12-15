package com.example.fitness.view

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fitness.databinding.ActivityReporteBinding
import com.example.fitness.model.entity.ClaseEntity
import com.example.fitness.model.entity.EntrenadorEntity
import com.example.fitness.view.adapters.*
import com.example.fitness.viewmodel.ReporteViewModel
import com.example.fitness.viewmodel.SocioViewModel

            class ReporteActivity : AppCompatActivity() {
                private lateinit var binding: ActivityReporteBinding
                private lateinit var reporteViewModel: ReporteViewModel
                private lateinit var socioViewModel: SocioViewModel

                // Adapters para cada tipo de reporte
                private lateinit var socioAdapter: SocioAdapter
                private lateinit var claseAdapter: ClaseAdapter
                private lateinit var entrenadorAdapter: EntrenadorAdapter
                private lateinit var inscripcionDetallesAdapter: InscripcionDetallesAdapter
                private lateinit var pagoDetallesAdapter: PagoDetallesAdapter

                // Estado actual del reporte
                private enum class TipoReporte {
                    SOCIOS, CLASES, INSCRIPCIONES, ENTRENADORES, PAGOS
                }

                private var reporteActual = TipoReporte.SOCIOS

                override fun onCreate(savedInstanceState: Bundle?) {
                    super.onCreate(savedInstanceState)
                    binding = ActivityReporteBinding.inflate(layoutInflater)
                    setContentView(binding.root)

                    // Inicializar ViewModels
                    reporteViewModel = ViewModelProvider(this).get(ReporteViewModel::class.java)
                    socioViewModel = ViewModelProvider(this).get(SocioViewModel::class.java)

                    // Inicializar adapters
                    socioAdapter = SocioAdapter { socio ->
                    mostrarDetallesSocio(socio)
        }

        claseAdapter = ClaseAdapter { clase ->
            // Mostrar detalles de la clase
            mostrarDetallesClase(clase)
        }
        entrenadorAdapter = EntrenadorAdapter { entrenador ->
            mostrarDetallesEntrenador(entrenador)
        }

        inscripcionDetallesAdapter = InscripcionDetallesAdapter()
        pagoDetallesAdapter = PagoDetallesAdapter()

        // Configurar RecyclerView
        binding.rvReportes.layoutManager = LinearLayoutManager(this)

        // Configurar observadores
        setupObservers()

        // Configurar botones
        setupButtons()

        // Cargar datos iniciales
        cargarDatosIniciales()
    }

    private fun setupObservers() {
        // Observar reporte de socios
        reporteViewModel.sociosReporte.observe(this) { socios ->
            socioAdapter.actualizarSocios(socios)
            binding.tvContador.text = "Socios: ${socios.size}"
        }

        // Observar reporte de clases
        reporteViewModel.clasesReporte.observe(this) { clases ->
            claseAdapter.actualizarClases(clases)
            binding.tvContador.text = "Clases: ${clases.size}"
        }

        // Observar reporte de inscripciones con detalles
        reporteViewModel.inscripcionesConDetalles.observe(this) { inscripciones ->
            inscripcionDetallesAdapter.actualizarInscripciones(inscripciones)
            binding.tvContador.text = "Inscripciones: ${inscripciones.size}"
        }

        // Observar totales pagados por inscripción
        reporteViewModel.totalPagado.observe(this) { totales ->
            inscripcionDetallesAdapter.setTotales(totales)
        }

        reporteViewModel.entrenadoresReporte.observe(this) { entrenadores ->
            entrenadorAdapter.actualizarEntrenadores(entrenadores)
            binding.tvContador.text = "Entrenadores: ${entrenadores.size}"
        }

        // Observar reporte de pagos con detalles
        reporteViewModel.pagosConDetalles.observe(this) { pagos ->
            pagoDetallesAdapter.actualizarPagos(pagos)
            binding.tvContador.text = "Pagos: ${pagos.size}"

            // Calcular total de pagos
            val total = pagos.sumOf { it.pago.monto }
            binding.tvTotal.text = "Total: Bs. ${String.format("%.2f", total)}"
        }

        // Observar estadísticas
        reporteViewModel.estadisticas.observe(this) { estadisticas ->
            binding.tvEstadisticas.text = """
                Total Socios: ${estadisticas.totalSocios}
                Socios Activos: ${estadisticas.sociosActivos}
                Total Clases: ${estadisticas.totalClases}
                Total Inscripciones: ${estadisticas.totalInscripciones}
                Total Pagos: ${estadisticas.totalPagos}
                Ingreso Total: Bs. ${String.format("%.2f", estadisticas.ingresoTotal)}
            """.trimIndent()
        }

        // Observar socios para el spinner
        socioViewModel.socios.observe(this) { socios ->
            val sociosList = socios.map { "${it.codigoSocio} - ${it.nombreCompleto}" }
            val adapterSpinner = ArrayAdapter(
                this,
                android.R.layout.simple_spinner_item,
                sociosList
            )
            adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spSocios.adapter = adapterSpinner
        }

        // Observar mensajes de error
        reporteViewModel.errorMessage.observe(this) { mensaje ->
            if (mensaje.isNotEmpty()) {
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupButtons() {
        // Botones de tipos de reporte
        binding.btnReporteSocios.setOnClickListener {
            mostrarReporteInscripciones()
        }

        binding.btnReporteClases.setOnClickListener {
            mostrarReporteClases()
        }

        binding.btnReporteEntrenadores.setOnClickListener {
            mostrarReporteEntrenadores()
        }

        binding.btnReportePagos.setOnClickListener {
            mostrarReportePagos()
        }

        /* Botones de filtros para socios
        binding.btnFiltrarActivos.setOnClickListener {
            reporteViewModel.cargarReporteSocios(true)
            binding.tvFiltroActual.text = "Filtro: Solo Activos"
        }

        binding.btnFiltrarTodosSocios.setOnClickListener {
            reporteViewModel.cargarReporteSocios(false)
            binding.tvFiltroActual.text = "Filtro: Todos"
        }*/

        binding.btnBuscarSocio.setOnClickListener {
            val nombre = binding.etBuscarSocio.text.toString().trim()
            if (nombre.isNotEmpty()) {
                reporteViewModel.buscarSocioPorNombre(nombre)
                binding.tvFiltroActual.text = "Búsqueda: $nombre"
            }
        }

        // Botones de filtros para inscripciones
        binding.btnFiltrarPorSocio.setOnClickListener {
            val pos = binding.spSocios.selectedItemPosition
            if (pos >= 0) {
                val socio = socioViewModel.socios.value?.get(pos)
                socio?.let {
                    reporteViewModel.cargarReporteInscripcionesPorSocio(it.codigoSocio)
                    binding.tvFiltroActual.text = "Socio: ${it.nombreCompleto}"
                }
            } else {
                Toast.makeText(this, "Seleccione un socio", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnVerTodasInscripciones.setOnClickListener {
            reporteViewModel.cargarReporteInscripciones()
            binding.tvFiltroActual.text = "Todas las inscripciones"
        }

        // Botones de filtros para pagos
        binding.btnFiltrarPorMes.setOnClickListener {
            val mes = binding.etMesFiltro.text.toString().trim()
            if (mes.isNotEmpty()) {
                reporteViewModel.cargarReportePagosPorMes(mes)
                binding.tvFiltroActual.text = "Mes: $mes"
            } else {
                Toast.makeText(this, "Ingrese un mes", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnFiltrarPagosPorSocio.setOnClickListener {
            val pos = binding.spSocios.selectedItemPosition
            if (pos >= 0) {
                val socio = socioViewModel.socios.value?.get(pos)
                socio?.let {
                    reporteViewModel.cargarReportePagosPorSocio(it.codigoSocio)
                    binding.tvFiltroActual.text = "Pagos de: ${it.nombreCompleto}"
                }
            } else {
                Toast.makeText(this, "Seleccione un socio", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnVerTodosPagos.setOnClickListener {
            reporteViewModel.cargarReportePagos()
            binding.tvFiltroActual.text = "Todos los pagos"
        }

        // Botón de búsqueda para clases
        binding.btnBuscarClase.setOnClickListener {
            val nombre = binding.etBuscarClase.text.toString().trim()
            if (nombre.isNotEmpty()) {
                reporteViewModel.buscarClasePorNombre(nombre)
                binding.tvFiltroActual.text = "Búsqueda: $nombre"
            }
        }

        binding.btnVerTodasClases.setOnClickListener {
            reporteViewModel.cargarReporteClases()
            binding.tvFiltroActual.text = "Todas las clases"
        }
    }

    private fun cargarDatosIniciales() {
        socioViewModel.cargarSocios()
        reporteViewModel.cargarReporteInscripciones()
        mostrarReporteInscripciones()
    }

    private fun mostrarReporteClases() {
        reporteActual = TipoReporte.CLASES
        binding.rvReportes.adapter = claseAdapter

        // Mostrar controles para clases
        binding.layoutFiltrosInscripciones.visibility = android.view.View.GONE
        binding.layoutFiltrosPagos.visibility = android.view.View.GONE
        binding.layoutBuscarClase.visibility = android.view.View.VISIBLE
        binding.layoutFiltrosEntrenadores.visibility = android.view.View.GONE
        binding.layoutTotal.visibility = android.view.View.GONE

        binding.tvTituloReporte.text = "REPORTE DE CLASES"
        reporteViewModel.cargarReporteClases()
        binding.tvFiltroActual.text = "Todas las clases"
    }

    private fun mostrarReporteInscripciones() {
        reporteActual = TipoReporte.INSCRIPCIONES
        binding.rvReportes.adapter = inscripcionDetallesAdapter

        // Mostrar controles para inscripciones
        binding.layoutFiltrosInscripciones.visibility = android.view.View.VISIBLE
        binding.layoutFiltrosPagos.visibility = android.view.View.GONE
        binding.layoutBuscarClase.visibility = android.view.View.GONE
        binding.layoutFiltrosEntrenadores.visibility = android.view.View.GONE
        binding.layoutTotal.visibility = android.view.View.GONE

        binding.tvTituloReporte.text = "REPORTES DE SOCIOS"
        reporteViewModel.cargarReporteInscripciones()
        binding.tvFiltroActual.text = "Todas las inscripciones"
    }

    private fun mostrarReporteEntrenadores() {
        reporteActual = TipoReporte.ENTRENADORES
        binding.rvReportes.adapter = entrenadorAdapter

        // Mostrar controles para entrenadores
        binding.layoutFiltrosInscripciones.visibility = android.view.View.GONE
        binding.layoutFiltrosPagos.visibility = android.view.View.GONE
        binding.layoutBuscarClase.visibility = android.view.View.GONE
        binding.layoutFiltrosEntrenadores.visibility = android.view.View.VISIBLE
        binding.layoutTotal.visibility = android.view.View.GONE

        binding.tvTituloReporte.text = "REPORTES DE ENTRENADORES"
        reporteViewModel.cargarReporteEntrenadores()
        binding.tvFiltroActual.text = "Todos los entrenadores"
    }

    private fun mostrarReportePagos() {
        reporteActual = TipoReporte.PAGOS
        binding.rvReportes.adapter = pagoDetallesAdapter

        // Mostrar controles para pagos
        binding.layoutFiltrosInscripciones.visibility = android.view.View.GONE
        binding.layoutFiltrosPagos.visibility = android.view.View.VISIBLE
        binding.layoutBuscarClase.visibility = android.view.View.GONE
        binding.layoutTotal.visibility = android.view.View.VISIBLE

        binding.tvTituloReporte.text = "REPORTE DE PAGOS"
        reporteViewModel.cargarReportePagos()
        binding.tvFiltroActual.text = "Todos los pagos"
    }

    private fun mostrarDetallesSocio(socio: com.example.fitness.model.entity.SocioEntity) {
        Toast.makeText(
            this,
            "Socio: ${socio.nombreCompleto}\nCI: ${socio.ci}\nEstado: ${if (socio.activo) "Activo" else "Inactivo"}",
            Toast.LENGTH_LONG
        ).show()
    }

    private fun mostrarDetallesClase(clase: ClaseEntity) {
        Toast.makeText(this,
            "Clase: ${clase.nombre}\nDuración: ${clase.horasPorSesion} horas\nPrecio: Bs. ${clase.precioMensualSugerido}",
            Toast.LENGTH_LONG
        ).show()
    }

    private fun mostrarDetallesEntrenador(entrenador: EntrenadorEntity){
        Toast.makeText(this,
            "Entrenador: ${entrenador.nombreCompleto}\nCelular: ${entrenador.celular}\nEspecialidades: ${entrenador.especialidades}",
            Toast.LENGTH_LONG
        ).show()
    }
}