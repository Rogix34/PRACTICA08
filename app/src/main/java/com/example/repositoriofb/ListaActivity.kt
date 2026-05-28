package com.example.repositoriofb

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class ListaActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: EstudianteAdapter

    private lateinit var estudiantesRef: DatabaseReference

    private val listaEstudiantes = mutableListOf<Estudiante>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        adapter = EstudianteAdapter(listaEstudiantes)

        recyclerView.adapter = adapter

        estudiantesRef =
            FirebaseDatabase.getInstance()
                .getReference("Estudiantes")

        leerDatos()
    }

    private fun leerDatos() {

        estudiantesRef.addValueEventListener(
            object : ValueEventListener {

                override fun onDataChange(
                    snapshot: DataSnapshot
                ) {

                    listaEstudiantes.clear()

                    for (dato in snapshot.children) {

                        val estudiante =
                            dato.getValue(
                                Estudiante::class.java
                            )

                        if (estudiante != null) {
                            listaEstudiantes.add(estudiante)
                        }
                    }

                    adapter.notifyDataSetChanged()
                }

                override fun onCancelled(
                    error: DatabaseError
                ) {
                }
            })
    }
}