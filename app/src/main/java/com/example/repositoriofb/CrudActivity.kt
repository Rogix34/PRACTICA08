package com.example.repositoriofb

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.*

class CrudActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etCarrera: EditText
    private lateinit var etCurso: EditText

    private lateinit var btnGuardar: Button
    private lateinit var btnActualizar: Button
    private lateinit var btnEliminar: Button

    private lateinit var estudiantesRef: DatabaseReference

    private var idSeleccionado = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crud)

        etNombre = findViewById(R.id.etNombre)
        etCarrera = findViewById(R.id.etCarrera)
        etCurso = findViewById(R.id.etCurso)

        btnGuardar = findViewById(R.id.btnGuardar)
        btnActualizar = findViewById(R.id.btnActualizar)
        btnEliminar = findViewById(R.id.btnEliminar)

        estudiantesRef =
            FirebaseDatabase.getInstance()
                .getReference("Estudiantes")
    }
}