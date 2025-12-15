package com.example.fitness.view

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fitness.databinding.ActivityMainBinding
import com.example.fitness.model.database.DatabaseInitializer

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // INICIALIZAR DATOS DE PRUEBA (esto es clave)
        DatabaseInitializer.initializeTestData(this)

        // Configurar listeners
        binding.btnSocios.setOnClickListener {
            startActivity(Intent(this, SocioActivity::class.java))
        }

        binding.btnClases.setOnClickListener {
            startActivity(Intent(this, ClaseActivity::class.java))
        }

        binding.btnEntrenadores.setOnClickListener {
            startActivity(Intent(this, EntrenadorActivity::class.java))
        }

        binding.btnInscripciones.setOnClickListener {
            startActivity(Intent(this, InscripcionActivity::class.java))
        }

        binding.btnPagos.setOnClickListener {
            // Verificar que hay inscripciones antes de abrir
            val database = com.example.fitness.model.database.DatabaseProvider.getDatabase(this)
            val inscripcionesCount = database.inscripcionDao().obtenerTodas().size

            if (inscripcionesCount > 0) {
                startActivity(Intent(this, PagoActivity::class.java))
            } else {
                Toast.makeText(this,
                    "No hay inscripciones. Primero cree inscripciones.",
                    Toast.LENGTH_LONG).show()
            }
        }

        binding.btnReportes.setOnClickListener {
            startActivity(Intent(this, ReporteActivity::class.java))
        }
    }
}