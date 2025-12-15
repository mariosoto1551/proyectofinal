package com.example.fitness.view

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fitness.databinding.ActivityClaseBinding
import com.example.fitness.view.adapters.ClaseAdapter
import com.example.fitness.viewmodel.ClaseViewModel

class ClaseActivity : AppCompatActivity() {
    private lateinit var binding: ActivityClaseBinding
    private lateinit var viewModel: ClaseViewModel
    private lateinit var adapter: ClaseAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityClaseBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(ClaseViewModel::class.java)

        adapter = ClaseAdapter { clase ->
            viewModel.eliminarClase(clase)
        }

        binding.rvClases.layoutManager = LinearLayoutManager(this)
        binding.rvClases.adapter = adapter

        viewModel.clases.observe(this) { clases ->
            adapter.actualizarClases(clases)
        }

        viewModel.errorMessage.observe(this) { mensaje ->
            if (mensaje.isNotEmpty()) {
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnAgregar.setOnClickListener {
            val nombre = binding.etNombre.text.toString().trim()
            val horas = binding.etHoras.text.toString().toDoubleOrNull()
            val precio = binding.etPrecio.text.toString().toDoubleOrNull()

            if (nombre.isNotEmpty() && horas != null && precio != null) {
                viewModel.insertarClase(nombre, horas, precio)
                binding.etNombre.text.clear()
                binding.etHoras.text.clear()
                binding.etPrecio.text.clear()
            } else {
                Toast.makeText(this, "Complete todos los campos correctamente", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBuscar.setOnClickListener {
            val nombre = binding.etBuscarNombre.text.toString().trim()
            if (nombre.isNotEmpty()) {
                viewModel.buscarClasesPorNombre(nombre)
            } else {
                viewModel.cargarClases()
            }
        }

        binding.btnVerTodas.setOnClickListener {
            viewModel.cargarClases()
        }

        viewModel.cargarClases()
    }
}