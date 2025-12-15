package com.example.fitness.view

import android.os.Bundle
import android.text.InputFilter
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fitness.databinding.ActivityPagoBinding
import com.example.fitness.view.adapters.PagoAdapter
import com.example.fitness.viewmodel.PagoViewModel

class PagoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPagoBinding
    private lateinit var pagoViewModel: PagoViewModel
    private lateinit var adapter: PagoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPagoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar ViewModel
        pagoViewModel = ViewModelProvider(this).get(PagoViewModel::class.java)

        // Configurar RecyclerView
        adapter = PagoAdapter { pago ->
            pagoViewModel.eliminarPago(pago)
        }

        binding.rvPagos.layoutManager = LinearLayoutManager(this)
        binding.rvPagos.adapter = adapter

        // Configurar filtros de entrada para el mes (MM/YYYY)
        configurarInputFilters()

        // Configurar botón Enter en campos
        configurarBotonEnter()

        // Observar LiveData
        setupObservers()

        // Configurar botones
        setupButtons()

        // Cargar datos iniciales
        pagoViewModel.cargarInscripciones()
    }

    private fun configurarInputFilters() {
        // Filtro para limitar longitud del mes (7 caracteres: MM/YYYY)
        binding.etMes.filters = arrayOf(InputFilter.LengthFilter(7))
        binding.etBuscarMes.filters = arrayOf(InputFilter.LengthFilter(7))

        // Ayuda visual para formato de mes
        binding.etMes.hint = "MM/AAAA (ej: 12/2024)"
        binding.etBuscarMes.hint = "MM/AAAA"
    }

    private fun configurarBotonEnter() {
        // Permitir usar Enter para avanzar entre campos
        binding.etMes.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT || actionId == EditorInfo.IME_ACTION_DONE) {
                binding.etMonto.requestFocus()
                true
            } else {
                false
            }
        }

        binding.etMonto.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                binding.btnAgregar.performClick()
                true
            } else {
                false
            }
        }
    }

    private fun setupObservers() {
        // Observar inscripciones para el spinner
        pagoViewModel.inscripciones.observe(this) { inscripciones ->
            if (inscripciones.isEmpty()) {
                Toast.makeText(this, "No hay inscripciones disponibles", Toast.LENGTH_LONG).show()
                binding.spInscripcion.adapter = null
            } else {
                val inscripcionesList = inscripciones.mapIndexed { index, inscripcion ->
                    "${index + 1}. Inscripción #${inscripcion.idInscripcion} - Socio: ${inscripcion.codigoSocio}"
                }

                val adapterSpinner = ArrayAdapter(
                    this,
                    android.R.layout.simple_spinner_item,
                    inscripcionesList
                )
                adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                binding.spInscripcion.adapter = adapterSpinner

                if (inscripcionesList.isNotEmpty()) {
                    binding.tvEstadoInscripciones.text = "Inscripciones disponibles: ${inscripcionesList.size}"
                }
            }
        }

        // Observar pagos
        pagoViewModel.pagos.observe(this) { pagos ->
            adapter.actualizarPagos(pagos)
            binding.tvCantidadPagos.text = "Pagos registrados: ${pagos.size}"
        }

        // Observar total pagado
        pagoViewModel.totalPagado.observe(this) { total ->
            binding.tvTotalPagado.text = "Total pagado: Bs. ${String.format("%.2f", total)}"
        }

        // Observar mensajes de error
        pagoViewModel.errorMessage.observe(this) { mensaje ->
            if (mensaje.isNotEmpty()) {
                binding.tvError.text = mensaje
                binding.tvError.visibility = TextView.VISIBLE
                // Ocultar mensaje después de 5 segundos
                binding.tvError.postDelayed({
                    binding.tvError.visibility = TextView.GONE
                    pagoViewModel.limpiarMensajes()
                }, 5000)
            } else {
                binding.tvError.visibility = TextView.GONE
            }
        }

        // Observar mensajes de éxito
        pagoViewModel.successMessage.observe(this) { mensaje ->
            if (mensaje.isNotEmpty()) {
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
                pagoViewModel.limpiarMensajes()
            }
        }
    }

    private fun setupButtons() {
        // Botón Agregar Pago (mejorado)
        binding.btnAgregar.setOnClickListener {
            agregarPago()
        }

        // Botón Buscar por Inscripción
        binding.btnBuscarInscripcion.setOnClickListener {
            buscarPorInscripcion()
        }

        // Botón Buscar por Mes
        binding.btnBuscarMes.setOnClickListener {
            buscarPorMes()
        }

        // Botón Ver Todos
        binding.btnVerTodos.setOnClickListener {
            pagoViewModel.cargarPagos()
            binding.etBuscarInscripcion.text.clear()
            binding.etBuscarMes.text.clear()
            Toast.makeText(this, "Mostrando todos los pagos", Toast.LENGTH_SHORT).show()
        }

        // Botón Limpiar Formulario
        binding.btnLimpiar.setOnClickListener {
            limpiarFormulario()
        }
    }

    private fun agregarPago() {
        val posInscripcion = binding.spInscripcion.selectedItemPosition
        val mes = binding.etMes.text.toString().trim()
        val montoText = binding.etMonto.text.toString().trim()

        // Validaciones paso a paso
        if (posInscripcion < 0) {
            mostrarError("Seleccione una inscripción")
            return
        }

        if (mes.isEmpty()) {
            mostrarError("Ingrese el mes (formato MM/AAAA)")
            binding.etMes.requestFocus()
            return
        }

        if (montoText.isEmpty()) {
            mostrarError("Ingrese el monto")
            binding.etMonto.requestFocus()
            return
        }

        val monto = montoText.toDoubleOrNull()
        if (monto == null || monto <= 0) {
            mostrarError("Ingrese un monto válido mayor a 0")
            binding.etMonto.requestFocus()
            return
        }

        // Validar formato de mes
        if (!mes.matches(Regex("\\d{2}/\\d{4}"))) {
            mostrarError("Formato de mes inválido. Use MM/AAAA (ej: 12/2024)")
            binding.etMes.requestFocus()
            return
        }

        // Validar mes lógico (01-12)
        val mesNumero = mes.substring(0, 2).toIntOrNull()
        if (mesNumero == null || mesNumero < 1 || mesNumero > 12) {
            mostrarError("El mes debe estar entre 01 y 12")
            binding.etMes.requestFocus()
            return
        }

        // Obtener ID de inscripción
        val inscripcion = pagoViewModel.inscripciones.value?.get(posInscripcion)
        if (inscripcion != null) {
            val exito = pagoViewModel.insertarPago(inscripcion.idInscripcion, mes, monto)
            if (exito) {
                limpiarFormulario()
                binding.etMes.requestFocus()
            }
        } else {
            mostrarError("Error al obtener inscripción seleccionada")
        }
    }

    private fun buscarPorInscripcion() {
        val idTexto = binding.etBuscarInscripcion.text.toString().trim()

        if (idTexto.isEmpty()) {
            mostrarError("Ingrese un ID de inscripción")
            return
        }

        val idInscripcion = idTexto.toIntOrNull()
        if (idInscripcion == null) {
            mostrarError("ID debe ser un número")
            return
        }

        pagoViewModel.cargarPagosPorInscripcion(idInscripcion)
        Toast.makeText(this, "Buscando pagos de inscripción #$idInscripcion", Toast.LENGTH_SHORT).show()
    }

    private fun buscarPorMes() {
        val mes = binding.etBuscarMes.text.toString().trim()

        if (mes.isEmpty()) {
            mostrarError("Ingrese un mes para buscar")
            return
        }

        if (!mes.matches(Regex("\\d{2}/\\d{4}"))) {
            mostrarError("Formato inválido. Use MM/AAAA")
            return
        }

        pagoViewModel.cargarPagosPorMes(mes)
        Toast.makeText(this, "Buscando pagos del mes $mes", Toast.LENGTH_SHORT).show()
    }

    private fun limpiarFormulario() {
        binding.etMes.text.clear()
        binding.etMonto.text.clear()
        binding.tvError.visibility = TextView.GONE
        binding.etMes.requestFocus()
    }

    private fun mostrarError(mensaje: String) {
        binding.tvError.text = mensaje
        binding.tvError.visibility = TextView.VISIBLE
    }
}