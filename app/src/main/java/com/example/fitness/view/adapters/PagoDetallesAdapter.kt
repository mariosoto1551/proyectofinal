package com.example.fitness.view.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fitness.databinding.ItemPagoDetalleBinding
import com.example.fitness.viewmodel.ReporteViewModel

class PagoDetallesAdapter : RecyclerView.Adapter<PagoDetallesAdapter.PagoDetallesViewHolder>() {

    private var pagos = listOf<ReporteViewModel.PagoConDetalles>()

    class PagoDetallesViewHolder(
        private val binding: ItemPagoDetalleBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(pagoDetalle: ReporteViewModel.PagoConDetalles) {
            binding.tvIdPago.text = "Pago #${pagoDetalle.pago.idPago}"
            binding.tvSocio.text = "Socio: ${pagoDetalle.socio?.nombreCompleto ?: "N/A"}"
            binding.tvClase.text = "Clase: ${pagoDetalle.clase?.nombre ?: "N/A"}"
            binding.tvMes.text = "Mes: ${pagoDetalle.pago.mes}"
            binding.tvMonto.text = "Monto: Bs. ${String.format("%.2f", pagoDetalle.pago.monto)}"
            binding.tvFechaInscripcion.text = "Inscripción #${pagoDetalle.inscripcion?.idInscripcion ?: "N/A"}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PagoDetallesViewHolder {
        val binding = ItemPagoDetalleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PagoDetallesViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PagoDetallesViewHolder, position: Int) {
        holder.bind(pagos[position])
    }

    override fun getItemCount(): Int = pagos.size

    fun actualizarPagos(nuevosPagos: List<ReporteViewModel.PagoConDetalles>) {
        pagos = nuevosPagos
        notifyDataSetChanged()
    }
}