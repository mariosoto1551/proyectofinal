package com.example.fitness.view.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fitness.databinding.ItemEntrenadorBinding
import com.example.fitness.model.entity.EntrenadorEntity

class EntrenadorAdapter(
    private val onEliminarClick: (EntrenadorEntity) -> Unit
) : RecyclerView.Adapter<EntrenadorAdapter.EntrenadorViewHolder>() {

    private var entrenadores = listOf<EntrenadorEntity>()

    class EntrenadorViewHolder(
        private val binding: ItemEntrenadorBinding,
        private val onEliminarClick: (EntrenadorEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(entrenador: EntrenadorEntity) {
            binding.tvCodigo.text = "Código: ${entrenador.codigoEntrenador}"
            binding.tvNombre.text = entrenador.nombreCompleto
            binding.tvCelular.text = "Celular: ${entrenador.celular}"
            binding.tvEspecialidades.text = "Especialidades: ${entrenador.especialidades}"
            binding.btnEliminar.setOnClickListener {
                onEliminarClick(entrenador)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntrenadorViewHolder {
        val binding = ItemEntrenadorBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return EntrenadorViewHolder(binding, onEliminarClick)
    }

    override fun onBindViewHolder(holder: EntrenadorViewHolder, position: Int) {
        holder.bind(entrenadores[position])
    }

    override fun getItemCount(): Int = entrenadores.size

    fun actualizarEntrenadores(nuevosEntrenadores: List<EntrenadorEntity>) {
        entrenadores = nuevosEntrenadores
        notifyDataSetChanged()
    }
}