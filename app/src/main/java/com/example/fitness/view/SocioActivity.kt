package com.example.fitness.view

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fitness.databinding.ActivitySocioBinding
import com.example.fitness.view.adapters.SocioAdapter  // ¡IMPORTANTE!
import com.example.fitness.viewmodel.SocioViewModel

class SocioActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySocioBinding
    private lateinit var viewModel: SocioViewModel
    private lateinit var adapter: SocioAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySocioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(SocioViewModel::class.java)

        adapter = SocioAdapter { socio ->
            viewModel.eliminarSocio(socio)
        }

        binding.rvSocios.layoutManager = LinearLayoutManager(this)
        binding.rvSocios.adapter = adapter

        viewModel.socios.observe(this) { socios ->
            adapter.actualizarSocios(socios)
        }

        viewModel.errorMessage.observe(this) { mensaje ->
            if (mensaje.isNotEmpty()) {
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnAgregar.setOnClickListener {
            val nombre = binding.etNombre.text.toString().trim()
            val ci = binding.etCi.text.toString().trim()
            val celular = binding.etCelular.text.toString().trim()
            val activo = binding.swActivo.isChecked

            if (nombre.isNotEmpty() && ci.isNotEmpty() && celular.isNotEmpty()) {
                viewModel.insertarSocio(nombre, ci, celular, activo)
                binding.etNombre.text.clear()
                binding.etCi.text.clear()
                binding.etCelular.text.clear()
            } else {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBuscar.setOnClickListener {
            val ci = binding.etBuscarCi.text.toString().trim()
            if (ci.isNotEmpty()) {
                viewModel.buscarSociosPorCI(ci)
            } else {
                viewModel.cargarSocios()
            }
        }

        binding.btnVerTodos.setOnClickListener {
            viewModel.cargarSocios()
        }

        binding.btnVerActivos.setOnClickListener {
            viewModel.cargarSociosActivos()
        }

        viewModel.cargarSocios()
    }
}