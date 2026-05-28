package com.example.repositoriofb

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EstudianteAdapter(
    private val lista: List<Estudiante>
) : RecyclerView.Adapter<EstudianteAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val tvNombre: TextView =
            itemView.findViewById(R.id.tvNombre)

        val tvCarrera: TextView =
            itemView.findViewById(R.id.tvCarrera)

        val tvCurso: TextView =
            itemView.findViewById(R.id.tvCurso)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val vista = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_estudiante,
                parent,
                false
            )

        return ViewHolder(vista)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val estudiante = lista[position]

        holder.tvNombre.text = estudiante.nombre
        holder.tvCarrera.text = estudiante.carrera
        holder.tvCurso.text = estudiante.curso
    }

    override fun getItemCount(): Int {
        return lista.size
    }
}