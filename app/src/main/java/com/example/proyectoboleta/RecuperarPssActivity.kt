package com.example.proyectoboleta

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import com.google.android.material.button.MaterialButton
import kotlin.compareTo

class RecuperarPssActivity : AppCompatActivity() {

    private lateinit var tilCorreo: TextInputLayout
    private lateinit var tietCorreo: TextInputEditText
    private lateinit var tilNuevaContrasena: TextInputLayout
    private lateinit var tietNuevaContrasena: TextInputEditText
    private lateinit var tilConfirmarContrasena: TextInputLayout
    private lateinit var tietConfirmarContrasena: TextInputEditText
    private lateinit var btnEnviarRecuperacion: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recuperar_pss)

        // Inicializar vistas con los IDs de tu layout
        tilCorreo = findViewById(R.id.tilCorreo)
        tietCorreo = findViewById(R.id.tietCorreo)
        tilNuevaContrasena = findViewById(R.id.tilClave2) // Se actualiza con el nuevo ID de contraseña
        tietNuevaContrasena = findViewById(R.id.tietClave2) // Se actualiza con el nuevo ID de contraseña
        tilConfirmarContrasena = findViewById(R.id.tilClave3) // Se actualiza con el nuevo ID de confirmación de contraseña
        tietConfirmarContrasena = findViewById(R.id.tietClave3) // Se actualiza con el nuevo ID de confirmación de contraseña
        btnEnviarRecuperacion = findViewById(R.id.btnEnviarRecuperacion) // El ID del botón debe estar en tu layout

        // Manejar el clic del botón de recuperar contraseña
        btnEnviarRecuperacion.setOnClickListener {
            val correo = tietCorreo.text.toString()
            val nuevaContrasena = tietNuevaContrasena.text.toString()
            val confirmarContrasena = tietConfirmarContrasena.text.toString()

            if (validarCampos(correo, nuevaContrasena, confirmarContrasena)) {
                // Aquí llamas al método para cambiar la contraseña en la base de datos.
                cambiarContraseña(correo, nuevaContrasena)
            }
        }
    }

    private fun validarCampos(correo: String, nuevaContrasena: String, confirmarContrasena: String): Boolean {
        // Validar correo
        if (correo.isBlank()) {
            tilCorreo.error = "El correo es obligatorio"
            return false
        } else {
            tilCorreo.isErrorEnabled = false
        }

        // Validar nueva contraseña
        if (nuevaContrasena.isBlank() || nuevaContrasena.length < 6) {
            tilNuevaContrasena.error = "La contraseña debe tener al menos 6 caracteres"
            return false
        } else {
            tilNuevaContrasena.isErrorEnabled = false
        }

        // Validar confirmación de la contraseña
        if (confirmarContrasena.isBlank()) {
            tilConfirmarContrasena.error = "Debes confirmar la contraseña"
            return false
        } else if (confirmarContrasena != nuevaContrasena) {
            tilConfirmarContrasena.error = "Las contraseñas no coinciden"
            return false
        } else {
            tilConfirmarContrasena.isErrorEnabled = false
        }

        return true
    }

    private fun cambiarContraseña(correo: String, nuevaContrasena: String) {
        // Aquí debes agregar el código para cambiar la contraseña en la base de datos
        // Supongamos que la base de datos ya tiene un método para actualizar la contraseña de un usuario.
        val dbHelper = DBHelper(this)
        val usuario = dbHelper.obtenerUsuarioPorCorreo(correo)

        if (usuario != null) {
            usuario.contraseña = nuevaContrasena
            val resultado = dbHelper.actualizarUsuario(usuario)
            if (resultado > 0) {
                // Contraseña actualizada correctamente
                Toast.makeText(this, "Contraseña actualizada correctamente", Toast.LENGTH_SHORT).show()
                finish()  // Cerrar la actividad y volver a la pantalla anterior
            } else {
                Toast.makeText(this, "Error al actualizar la contraseña", Toast.LENGTH_SHORT).show()
            }
        } else {
            // Si no se encuentra el usuario
            Toast.makeText(this, "No se encontró un usuario con ese correo", Toast.LENGTH_SHORT).show()
        }
    }
}