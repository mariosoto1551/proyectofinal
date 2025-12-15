package com.example.fitness.view

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fitness.databinding.ActivityEntrenadorBinding
import com.example.fitness.view.adapters.EntrenadorAdapter  // ¡IMPORTANTE!
import com.example.fitness.viewmodel.EntrenadorViewModel

class EntrenadorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEntrenadorBinding
    private lateinit var viewModel: EntrenadorViewModel
    private lateinit var adapter: EntrenadorAdapter  // ¡Asegúrate que dice EntrenadorAdapter!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEntrenadorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(EntrenadorViewModel::class.java)

        adapter = EntrenadorAdapter { entrenador ->  // ¡Asegúrate que dice EntrenadorAdapter!
            viewModel.eliminarEntrenador(entrenador)
        }

        binding.rvEntrenadores.layoutManager = LinearLayoutManager(this)
        binding.rvEntrenadores.adapter = adapter

        viewModel.entrenadores.observe(this) { entrenadores ->
            adapter.actualizarEntrenadores(entrenadores)
        }

        viewModel.errorMessage.observe(this) { mensaje ->
            if (mensaje.isNotEmpty()) {
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnAgregar.setOnClickListener {
            val nombre = binding.etNombre.text.toString().trim()
            val celular = binding.etCelular.text.toString().trim()
            val especialidades = binding.etEspecialidades.text.toString().trim()

            if (nombre.isNotEmpty() && celular.isNotEmpty() && especialidades.isNotEmpty()) {
                viewModel.insertarEntrenador(nombre, celular, especialidades)
                binding.etNombre.text.clear()
                binding.etCelular.text.clear()
                binding.etEspecialidades.text.clear()
            } else {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBuscar.setOnClickListener {
            val nombre = binding.etBuscarNombre.text.toString().trim()
            if (nombre.isNotEmpty()) {
                viewModel.buscarEntrenadoresPorNombre(nombre)
            } else {
                viewModel.cargarEntrenadores()
            }
        }

        binding.btnVerTodos.setOnClickListener {
            viewModel.cargarEntrenadores()
        }

        viewModel.cargarEntrenadores()
    }
}