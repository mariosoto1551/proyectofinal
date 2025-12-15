package com.example.fitness.view.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fitness.databinding.ItemSocioBinding
import com.example.fitness.model.entity.SocioEntity

class SocioAdapter(
    private val onEliminarClick: (SocioEntity) -> Unit
) : RecyclerView.Adapter<SocioAdapter.SocioViewHolder>() {

    private var socios = listOf<SocioEntity>()

    class SocioViewHolder(
        private val binding: ItemSocioBinding,
        private val onEliminarClick: (SocioEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(socio: SocioEntity) {
            binding.tvCodigo.text = "Código: ${socio.codigoSocio}"
            binding.tvNombre.text = socio.nombreCompleto
            binding.tvCi.text = "CI: ${socio.ci}"
            binding.tvCelular.text = "Celular: ${socio.celular}"
            binding.tvEstado.text = if (socio.activo) "ACTIVO" else "INACTIVO"
            binding.btnEliminar.setOnClickListener {
                onEliminarClick(socio)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SocioViewHolder {
        val binding = ItemSocioBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SocioViewHolder(binding, onEliminarClick)
    }

    override fun onBindViewHolder(holder: SocioViewHolder, position: Int) {
        holder.bind(socios[position])
    }

    override fun getItemCount(): Int = socios.size

    fun actualizarSocios(nuevosSocios: List<SocioEntity>) {
        socios = nuevosSocios
        notifyDataSetChanged()
    }
}