package com.example.kotlin_android

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText // Importación necesaria
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Buscamos el EditText por su ID
        val campoNombre: EditText = findViewById(R.id.nombre)
        val boton: Button = findViewById(R.id.boton)

        boton.setOnClickListener {
            // 2. Obtenemos el texto que el usuario escribió
            val nombre = campoNombre.text.toString()

            val intent = Intent(this, MySecondActivity::class.java)
            // 3. Ahora 'nombre' ya existe y tiene el valor del cuadro de texto
            intent.putExtra("nombre usuario", nombre)
            startActivity(intent)
        }
    }
}