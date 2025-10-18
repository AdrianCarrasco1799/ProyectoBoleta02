package com.example.proyectoboleta

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)

        // Ajuste automático de insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Botón Cerrar Sesión
        val btnCerrarSesion = findViewById<Button>(R.id.btnCerrarSesion)
        btnCerrarSesion.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Cierra MenuActivity
        }

        val btnGenerarBoletas = findViewById<Button>(R.id.btnGenerarBoletas)
        btnGenerarBoletas.setOnClickListener {
            val intent = Intent(this, GenerarBoletaActivity::class.java)
            startActivity(intent)
        }
        val btnVerBoletas = findViewById<Button>(R.id.btnVerBoletas)
        btnVerBoletas.setOnClickListener {
            val intent = Intent(this, VerBoletaActivity::class.java)
            startActivity(intent)
        }
    }
}