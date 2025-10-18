package com.example.proyectoboleta

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.textfield.TextInputEditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var tvRecuperarPss: TextView? = null
    private var tvRegistro: TextView? = null
    private lateinit var btnIniciarSesion: Button
    private lateinit var tietCorreo: TextInputEditText
    private lateinit var tietClave: TextInputEditText
    private var switchTerminos: Switch? = null

    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_acceso)

        // Inicializar BD
        dbHelper = DBHelper(this)

        // Enlazar vistas
        tvRecuperarPss = findViewById(R.id.tvRecuperarPss)
        tvRegistro = findViewById(R.id.tvRegistro)
        btnIniciarSesion = findViewById(R.id.btnInicio)
        tietCorreo = findViewById(R.id.tietCorreo)
        tietClave = findViewById(R.id.tietClave)
        switchTerminos = findViewById(R.id.switchTerminos)

        // Ir a pantalla de Registro
        tvRegistro?.setOnClickListener {
            cambioActivity(RegistroActivity::class.java)
        }

        tvRecuperarPss?.setOnClickListener {
            cambioActivity(RecuperarPssActivity::class.java)
        }

        // Iniciar Sesión
        btnIniciarSesion.setOnClickListener {
            val correo = tietCorreo.text.toString().trim()
            val clave = tietClave.text.toString().trim()

            if (correo.isEmpty() || clave.isEmpty()) {
                Toast.makeText(this, "Ingrese correo y contraseña", Toast.LENGTH_SHORT).show()
            } else if (switchTerminos != null && !switchTerminos!!.isChecked) {
                Toast.makeText(this, "Debe aceptar los términos y condiciones", Toast.LENGTH_SHORT).show()
            } else {
                // 🔹 Obtener el nombre del usuario
                val nombreUsuario = dbHelper.obtenerNombreUsuario(correo, clave)

                if (nombreUsuario != null) {
                    Toast.makeText(this, "Bienvenido $nombreUsuario", Toast.LENGTH_SHORT).show()

                    // Pasar el nombre al MenuActivity
                    val intent = Intent(this, MenuActivity::class.java)
                    intent.putExtra("NOMBRE_USUARIO", nombreUsuario)
                    startActivity(intent)

                } else {
                    Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun cambioActivity(activityDestino: Class<out Activity>) {
        val intent = Intent(this, activityDestino)
        startActivity(intent)
    }
}