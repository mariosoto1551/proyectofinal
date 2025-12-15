package com.example.fitness.view.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fitness.databinding.ItemClaseBinding
import com.example.fitness.model.entity.ClaseEntity

class ClaseAdapter(
    private val onEliminarClick: (ClaseEntity) -> Unit
) : RecyclerView.Adapter<ClaseAdapter.ClaseViewHolder>() {

    private var clases = listOf<ClaseEntity>()

    class ClaseViewHolder(
        private val binding: ItemClaseBinding,
        private val onEliminarClick: (ClaseEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(clase: ClaseEntity) {
            binding.tvCodigo.text = "ID: ${clase.idClase}"
            binding.tvNombre.text = clase.nombre
            binding.tvHoras.text = "Horas: ${clase.horasPorSesion}"
            binding.tvPrecio.text = "Precio: Bs. ${clase.precioMensualSugerido}"
            binding.btnEliminar.setOnClickListener {
                onEliminarClick(clase)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClaseViewHolder {
        val binding = ItemClaseBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ClaseViewHolder(binding, onEliminarClick)
    }

    override fun onBindViewHolder(holder: ClaseViewHolder, position: Int) {
        holder.bind(clases[position])
    }

    override fun getItemCount(): Int = clases.size

    fun actualizarClases(nuevasClases: List<ClaseEntity>) {
        clases = nuevasClases
        notifyDataSetChanged()
    }
}