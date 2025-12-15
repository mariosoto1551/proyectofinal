package com.example.fitness.view.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fitness.databinding.ItemInscripcionDetalleBinding
import com.example.fitness.viewmodel.ReporteViewModel

class InscripcionDetallesAdapter :
    RecyclerView.Adapter<InscripcionDetallesAdapter.InscripcionDetallesViewHolder>() {

    // Lista de inscripciones con detalles
    private var inscripciones =
        listOf<ReporteViewModel.InscripcionConDetalles>()

    // Mapa auxiliar: idInscripcion -> total pagado
    private var totalesPorInscripcion: Map<Int, Double> = emptyMap()

    class InscripcionDetallesViewHolder(
        private val binding: ItemInscripcionDetalleBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(
            inscripcionDetalle: ReporteViewModel.InscripcionConDetalles,
            totales: Map<Int, Double>
        ) {
            val id = inscripcionDetalle.inscripcion.idInscripcion
            val total = totales[id] ?: 0.0

            binding.tvIdInscripcion.text =
                "Inscripción #$id"

            binding.tvSocio.text =
                "Socio: ${inscripcionDetalle.socio?.nombreCompleto ?: "N/A"}"

            binding.tvClase.text =
                "Clase: ${inscripcionDetalle.clase?.nombre ?: "N/A"}"

            binding.tvPagos.text =
                "Total pagado: Bs. $total"

            binding.tvEntrenador.text =
                "Entrenador: ${inscripcionDetalle.entrenador?.nombreCompleto ?: "N/A"}"

            binding.tvFecha.text =
                "Fecha: ${inscripcionDetalle.inscripcion.fechaInscripcion}"
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): InscripcionDetallesViewHolder {
        val binding = ItemInscripcionDetalleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return InscripcionDetallesViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: InscripcionDetallesViewHolder,
        position: Int
    ) {
        holder.bind(inscripciones[position], totalesPorInscripcion)
    }

    override fun getItemCount(): Int = inscripciones.size

    fun actualizarInscripciones(
        nuevasInscripciones: List<ReporteViewModel.InscripcionConDetalles>
    ) {
        inscripciones = nuevasInscripciones
        notifyDataSetChanged()
    }

    fun setTotales(totales: Map<Int, Double>) {
        totalesPorInscripcion = totales
        notifyDataSetChanged()
    }
}
