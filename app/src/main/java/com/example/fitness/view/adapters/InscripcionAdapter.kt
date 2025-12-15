package com.example.fitness.view.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fitness.databinding.ItemInscripcionBinding
import com.example.fitness.model.entity.InscripcionEntity

class InscripcionAdapter(
    private val onEliminarClick: (InscripcionEntity) -> Unit
) : RecyclerView.Adapter<InscripcionAdapter.InscripcionViewHolder>() {

    private var inscripciones = listOf<InscripcionEntity>()

    class InscripcionViewHolder(
        private val binding: ItemInscripcionBinding,
        private val onEliminarClick: (InscripcionEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(inscripcion: InscripcionEntity) {
            binding.tvId.text = "ID: ${inscripcion.idInscripcion}"
            binding.tvSocio.text = "Socio ID: ${inscripcion.codigoSocio}"
            binding.tvClase.text = "Clase ID: ${inscripcion.idClase}"
            binding.tvEntrenador.text = "Entrenador ID: ${inscripcion.codigoEntrenador}"
            binding.tvFecha.text = "Fecha: ${inscripcion.fechaInscripcion}"
            binding.btnEliminar.setOnClickListener {
                onEliminarClick(inscripcion)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InscripcionViewHolder {
        val binding = ItemInscripcionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return InscripcionViewHolder(binding, onEliminarClick)
    }

    override fun onBindViewHolder(holder: InscripcionViewHolder, position: Int) {
        holder.bind(inscripciones[position])
    }

    override fun getItemCount(): Int = inscripciones.size

    fun actualizarInscripciones(nuevasInscripciones: List<InscripcionEntity>) {
        inscripciones = nuevasInscripciones
        notifyDataSetChanged()
    }
}