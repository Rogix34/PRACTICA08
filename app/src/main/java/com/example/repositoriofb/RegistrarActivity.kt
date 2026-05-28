package com.example.repositoriofb

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class RegistrarActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etCarrera: EditText
    private lateinit var etCurso: EditText
    private lateinit var btnGuardar: Button

    private lateinit var estudiantesRef: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrar)

        etNombre = findViewById(R.id.etNombre)
        etCarrera = findViewById(R.id.etCarrera)
        etCurso = findViewById(R.id.etCurso)
        btnGuardar = findViewById(R.id.btnGuardar)

        estudiantesRef =
            FirebaseDatabase.getInstance().getReference("Estudiantes")

        btnGuardar.setOnClickListener {
            registrarEstudiante()
        }
    }

    private fun registrarEstudiante() {

        val nombre = etNombre.text.toString().trim()
        val carrera = etCarrera.text.toString().trim()
        val curso = etCurso.text.toString().trim()

        if (nombre.isEmpty() ||
            carrera.isEmpty() ||
            curso.isEmpty()) {

            Toast.makeText(
                this,
                "Complete todos los campos",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        val id = estudiantesRef.push().key ?: return

        val estudiante = Estudiante(
            id,
            nombre,
            carrera,
            curso
        )

        estudiantesRef.child(id)
            .setValue(estudiante)
            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Registrado correctamente",
                    Toast.LENGTH_SHORT
                ).show()

                limpiar()
            }
    }

    private fun limpiar() {
        etNombre.text.clear()
        etCarrera.text.clear()
        etCurso.text.clear()
    }
}