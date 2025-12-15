package com.example.fitness.view.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fitness.databinding.ItemPagoBinding
import com.example.fitness.model.entity.PagoEntity

class PagoAdapter(
    private val onEliminarClick: (PagoEntity) -> Unit
) : RecyclerView.Adapter<PagoAdapter.PagoViewHolder>() {

    private var pagos = listOf<PagoEntity>()

    class PagoViewHolder(
        private val binding: ItemPagoBinding,
        private val onEliminarClick: (PagoEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(pago: PagoEntity) {
            binding.tvId.text = "ID: ${pago.idPago}"
            binding.tvInscripcion.text = "Inscripción ID: ${pago.idInscripcion}"
            binding.tvMes.text = "Mes: ${pago.mes}"
            binding.tvMonto.text = "Monto: Bs. ${pago.monto}"
            binding.btnEliminar.setOnClickListener {
                onEliminarClick(pago)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PagoViewHolder {
        val binding = ItemPagoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PagoViewHolder(binding, onEliminarClick)
    }

    override fun onBindViewHolder(holder: PagoViewHolder, position: Int) {
        holder.bind(pagos[position])
    }

    override fun getItemCount(): Int = pagos.size

    fun actualizarPagos(nuevosPagos: List<PagoEntity>) {
        pagos = nuevosPagos
        notifyDataSetChanged()
    }
}