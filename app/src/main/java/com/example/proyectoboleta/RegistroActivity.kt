package com.example.proyectoboleta

import android.content.Intent
import android.os.Bundle
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText

class RegistroActivity : AppCompatActivity() {

    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)

        // Ajuste automático de insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Inicializamos DBHelper
        dbHelper = DBHelper(this)

        // Referencias a los campos de la UI
        val tietNombres = findViewById<TextInputEditText>(R.id.tietNombres)
        val tietApellidos = findViewById<TextInputEditText>(R.id.tietApellidos)
        val tietCorreo = findViewById<TextInputEditText>(R.id.tietCorreo)
        val tietClave = findViewById<TextInputEditText>(R.id.tietClave)
        val tietClave2 = findViewById<TextInputEditText>(R.id.tietClave2)
        val rgSexo = findViewById<RadioGroup>(R.id.rgSexo)
        val cbTerminos = findViewById<CheckBox>(R.id.checkbox)
        val fabGuardar = findViewById<FloatingActionButton>(R.id.fabGuardar)

        fabGuardar.setOnClickListener {
            val nombres = tietNombres.text.toString().trim()
            val apellidos = tietApellidos.text.toString().trim()
            val correo = tietCorreo.text.toString().trim()
            val clave = tietClave.text.toString()
            val clave2 = tietClave2.text.toString()

            val sexoSeleccionado = when (rgSexo.checkedRadioButtonId) {
                -1 -> "No seleccionado"
                else -> findViewById<RadioButton>(rgSexo.checkedRadioButtonId).text.toString()
            }

            // Validaciones
            if (nombres.isEmpty() || apellidos.isEmpty() || correo.isEmpty() || clave.isEmpty()) {
                Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (clave != clave2) {
                Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!cbTerminos.isChecked) {
                Toast.makeText(this, "Debes aceptar los términos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Crear objeto Usuario
            val usuario = Usuario(
                nombres = nombres,
                apellidos = apellidos,
                correo = correo,
                contraseña = clave,
                sexo = sexoSeleccionado,
                aceptaTerminos = cbTerminos.isChecked
            )

            // Insertar en la base de datos
            val resultado = dbHelper.insertarUsuario(usuario)

            if (resultado != -1L) {
                Toast.makeText(this, "Usuario registrado con éxito", Toast.LENGTH_SHORT).show()

                // Abrir MainActivity
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)

                // Cerrar RegistroActivity
                finish()
            } else {
                Toast.makeText(this, "Error al registrar usuario", Toast.LENGTH_SHORT).show()
            }
        }
    }
}