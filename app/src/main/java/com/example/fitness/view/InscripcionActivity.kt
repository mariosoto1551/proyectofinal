package com.example.fitness.view

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fitness.databinding.ActivityInscripcionBinding
import com.example.fitness.view.adapters.InscripcionAdapter
import com.example.fitness.viewmodel.InscripcionViewModel
import com.example.fitness.viewmodel.SocioViewModel
import com.example.fitness.viewmodel.ClaseViewModel
import com.example.fitness.viewmodel.EntrenadorViewModel

class InscripcionActivity : AppCompatActivity() {
    private lateinit var binding: ActivityInscripcionBinding
    private lateinit var inscripcionViewModel: InscripcionViewModel
    private lateinit var socioViewModel: SocioViewModel
    private lateinit var claseViewModel: ClaseViewModel
    private lateinit var entrenadorViewModel: EntrenadorViewModel
    private lateinit var adapter: InscripcionAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInscripcionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar ViewModels
        inscripcionViewModel = ViewModelProvider(this).get(InscripcionViewModel::class.java)
        socioViewModel = ViewModelProvider(this).get(SocioViewModel::class.java)
        claseViewModel = ViewModelProvider(this).get(ClaseViewModel::class.java)
        entrenadorViewModel = ViewModelProvider(this).get(EntrenadorViewModel::class.java)

        adapter = InscripcionAdapter { inscripcion ->
            inscripcionViewModel.eliminarInscripcion(inscripcion)
        }

        binding.rvInscripciones.layoutManager = LinearLayoutManager(this)
        binding.rvInscripciones.adapter = adapter

        inscripcionViewModel.inscripciones.observe(this) { inscripciones ->
            adapter.actualizarInscripciones(inscripciones)
        }

        inscripcionViewModel.errorMessage.observe(this) { mensaje ->
            if (mensaje.isNotEmpty()) {
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
            }
        }

        // Observar socios para Spinner
        socioViewModel.socios.observe(this) { socios ->
            val sociosList = socios.map { "${it.codigoSocio} - ${it.nombreCompleto}" }
            val adapterSpinner = ArrayAdapter(
                this,
                android.R.layout.simple_spinner_item,
                sociosList
            )
            adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spSocio.adapter = adapterSpinner
        }

        // Observar clases para Spinner
        claseViewModel.clases.observe(this) { clases ->
            val clasesList = clases.map { "${it.idClase} - ${it.nombre}" }
            val adapterSpinner = ArrayAdapter(
                this,
                android.R.layout.simple_spinner_item,
                clasesList
            )
            adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spClase.adapter = adapterSpinner
        }

        // Observar entrenadores para Spinner
        entrenadorViewModel.entrenadores.observe(this) { entrenadores ->
            val entrenadoresList = entrenadores.map { "${it.codigoEntrenador} - ${it.nombreCompleto}" }
            val adapterSpinner = ArrayAdapter(
                this,
                android.R.layout.simple_spinner_item,
                entrenadoresList
            )
            adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.spEntrenador.adapter = adapterSpinner
        }

        binding.btnAgregar.setOnClickListener {
            val posSocio = binding.spSocio.selectedItemPosition
            val posClase = binding.spClase.selectedItemPosition
            val posEntrenador = binding.spEntrenador.selectedItemPosition
            val fecha = binding.etFecha.text.toString().trim()

            if (posSocio >= 0 && posClase >= 0 && posEntrenador >= 0 && fecha.isNotEmpty()) {
                val socio = socioViewModel.socios.value?.get(posSocio)
                val clase = claseViewModel.clases.value?.get(posClase)
                val entrenador = entrenadorViewModel.entrenadores.value?.get(posEntrenador)

                if (socio != null && clase != null && entrenador != null) {
                    inscripcionViewModel.insertarInscripcion(
                        socio.codigoSocio,
                        clase.idClase,
                        entrenador.codigoEntrenador,
                        fecha
                    )
                    binding.etFecha.text.clear()
                }
            } else {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBuscarSocio.setOnClickListener {
            val nombreSocio = binding.etBuscarSocio.text.toString().trim()
            if (nombreSocio.isNotEmpty()) {
                inscripcionViewModel.buscarInscripcionesPorSocio(nombreSocio)
            } else {
                inscripcionViewModel.cargarInscripciones()
            }
        }

        binding.btnVerTodas.setOnClickListener {
            inscripcionViewModel.cargarInscripciones()
        }

        socioViewModel.cargarSocios()
        claseViewModel.cargarClases()
        entrenadorViewModel.cargarEntrenadores()
        inscripcionViewModel.cargarInscripciones()
    }
}