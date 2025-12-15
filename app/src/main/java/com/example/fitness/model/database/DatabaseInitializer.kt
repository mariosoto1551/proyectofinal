package com.example.fitness.model.database

import android.content.Context
import android.widget.Toast
import com.example.fitness.model.entity.PagoEntity
import java.text.SimpleDateFormat
import java.util.*

object DatabaseInitializer {
    fun initializeTestData(context: Context) {
        val database = DatabaseProvider.getDatabase(context)
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val fechaActual = dateFormat.format(Date())

        try {
            // 1. Creación de la base de datos de la aplicación con 15 socios
            val sociosCount = database.socioDao().obtenerTodos().size
            if (sociosCount == 0) {
                database.socioDao().insertarSocio(
                    com.example.fitness.model.entity.SocioEntity(
                        nombreCompleto = "Henry Estrada",
                        ci = "9845127",
                        celular = "71754886",
                        activo = true
                    )
                )
                database.socioDao().insertarSocio(
                    com.example.fitness.model.entity.SocioEntity(
                        nombreCompleto = "Grisel Cardozo",
                        ci = "8471234",
                        celular = "65720082",
                        activo = true
                    )
                )
                database.socioDao().insertarSocio(
                    com.example.fitness.model.entity.SocioEntity(
                        nombreCompleto = "Dilan Pozo",
                        ci = "9123485",
                        celular = "72275175",
                        activo = false
                    )
                )
                database.socioDao().insertarSocio(
                    com.example.fitness.model.entity.SocioEntity(
                        nombreCompleto = "Josue Linares",
                        ci = "9496361",
                        celular = "63827340",
                        activo = true
                    )
                )
                database.socioDao().insertarSocio(
                    com.example.fitness.model.entity.SocioEntity(
                        nombreCompleto = "Andres Montaño",
                        ci = "9471243",
                        celular = "77992918",
                        activo = false
                    )
                )
                database.socioDao().insertarSocio(
                    com.example.fitness.model.entity.SocioEntity(
                        nombreCompleto = "Mijail Mamani",
                        ci = "10427853",
                        celular = "72256579",
                        activo = true
                    )
                )
                database.socioDao().insertarSocio(
                    com.example.fitness.model.entity.SocioEntity(
                        nombreCompleto = "Brandon Rojas",
                        ci = "9784561",
                        celular = "78340885",
                        activo = false
                    )
                )
                database.socioDao().insertarSocio(
                    com.example.fitness.model.entity.SocioEntity(
                        nombreCompleto = "Alexander Gomez",
                        ci = "14784420",
                        celular = "76448373",
                        activo = true
                    )
                )
                database.socioDao().insertarSocio(
                    com.example.fitness.model.entity.SocioEntity(
                        nombreCompleto = "Joyce Tapia",
                        ci = "9000471",
                        celular = "71605229",
                        activo = true
                    )
                )

                database.socioDao().insertarSocio(
                    com.example.fitness.model.entity.SocioEntity(
                        nombreCompleto = "Jose Rodriguez",
                        ci = "9984001",
                        celular = "67468411",
                        activo = true
                    )
                )
            }

            // 2. Añadir a la base de datos 10 nuevas clases
            val clasesCount = database.claseDao().obtenerTodas().size
            if (clasesCount == 0) {
                database.claseDao().insertarClase(
                    com.example.fitness.model.entity.ClaseEntity(
                        nombre = "Spinning",
                        horasPorSesion = 1.5,
                        precioMensualSugerido = 300.0
                    )
                )
                database.claseDao().insertarClase(
                    com.example.fitness.model.entity.ClaseEntity(
                        nombre = "Yoga",
                        horasPorSesion = 1.0,
                        precioMensualSugerido = 250.0
                    )
                )
                database.claseDao().insertarClase(
                    com.example.fitness.model.entity.ClaseEntity(
                        nombre = "Aeróbicos",
                        horasPorSesion = 2.0,
                        precioMensualSugerido = 150.0
                    )
                )
                database.claseDao().insertarClase(
                    com.example.fitness.model.entity.ClaseEntity(
                        nombre = "Cardio",
                        horasPorSesion = 1.0,
                        precioMensualSugerido = 200.0
                    )
                )
                database.claseDao().insertarClase(
                    com.example.fitness.model.entity.ClaseEntity(
                        nombre = "CrossFit",
                        horasPorSesion = 1.5,
                        precioMensualSugerido = 300.0
                    )
                )
            }

            // 3. Crear y añadir 3 entrenadores a la base de datos
            val entrenadoresCount = database.entrenadorDao().obtenerTodos().size
            if (entrenadoresCount == 0) {
                database.entrenadorDao().insertarEntrenador(
                    com.example.fitness.model.entity.EntrenadorEntity(
                        nombreCompleto = "Wilfredo Loayza",
                        celular = "74144830",
                        especialidades = "Spinning, Cardio, Yoga"
                    )
                )
                database.entrenadorDao().insertarEntrenador(
                    com.example.fitness.model.entity.EntrenadorEntity(
                        nombreCompleto = "Celia Rodriguez",
                        celular = "62012345",
                        especialidades = "Yoga, Aeróbicos, Crosfit"
                    )
                )
                database.entrenadorDao().insertarEntrenador(
                    com.example.fitness.model.entity.EntrenadorEntity(
                        nombreCompleto = "Luis Fernández",
                        celular = "73045678",
                        especialidades = "Spinning, Crossfit, Aeróbicos"
                    )
                )
            }

            // 4. Inscribir socios en la base de datos
            val inscripcionesCount = database.inscripcionDao().obtenerTodas().size
            if (inscripcionesCount == 0) {
                // Inscripción 1:
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 1,
                        idClase = 1,
                        codigoEntrenador = 1,
                        fechaInscripcion = fechaActual
                    )
                )

                // Inscripción 2:
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 2,
                        idClase = 2,
                        codigoEntrenador = 2,
                        fechaInscripcion = fechaActual
                    )
                )

                // Inscripción 3:
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 3,
                        idClase = 3,
                        codigoEntrenador = 2,
                        fechaInscripcion = fechaActual
                    )
                )

                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 4,
                        idClase = 4,
                        codigoEntrenador = 1,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 5,
                        idClase = 5,
                        codigoEntrenador = 3,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 6,
                        idClase = 5,
                        codigoEntrenador = 1,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 7,
                        idClase = 3,
                        codigoEntrenador = 2,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 8,
                        idClase = 4,
                        codigoEntrenador = 1,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 9,
                        idClase = 5,
                        codigoEntrenador = 3,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 10,
                        idClase = 1,
                        codigoEntrenador = 3,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 7,
                        idClase = 4,
                        codigoEntrenador = 1,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 4,
                        idClase = 2,
                        codigoEntrenador = 2,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 9,
                        idClase = 2,
                        codigoEntrenador = 2,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 1,
                        idClase = 3,
                        codigoEntrenador = 2,
                        fechaInscripcion = fechaActual
                    )
                )
                database.inscripcionDao().insertarInscripcion(
                    com.example.fitness.model.entity.InscripcionEntity(
                        codigoSocio = 7,
                        idClase = 1,
                        codigoEntrenador = 3,
                        fechaInscripcion = fechaActual
                    )
                )

                Toast.makeText(context, "Datos de prueba creados: 15 inscripciones", Toast.LENGTH_SHORT).show()
            }

            // 4. Registrar pagos en la base de datos
            val pagosCount = database.pagoDao().obtenerTodos().size
            if (pagosCount == 0) {
                database.pagoDao().insertarPago(
                    PagoEntity(
                        idInscripcion = 1,
                        mes = "01/2023",
                        monto = 300.0
                    )

                )

                database.pagoDao().insertarPago(
                    PagoEntity(
                        idInscripcion = 3,
                        mes = "06/2025",
                        monto = 250.0
                    )

                )

                database.pagoDao().insertarPago(
                    PagoEntity(
                        idInscripcion = 5,
                        mes = "07/2024",
                        monto = 200.0
                    )

                )

                database.pagoDao().insertarPago(
                    PagoEntity(
                        idInscripcion = 4,
                        mes = "11/2023",
                        monto = 350.0
                    )

                )
            }

        } catch (e: Exception) {
            Toast.makeText(context, "Error inicializando datos: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}