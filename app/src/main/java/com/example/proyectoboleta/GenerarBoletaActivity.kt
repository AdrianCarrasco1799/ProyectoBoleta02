package com.example.proyectoboleta

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import androidx.appcompat.app.AppCompatActivity

class GenerarBoletaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_generar_boleta)

        // Inicializar los componentes de la vista para el primer set de campos
        val spinnerTipoDocumento: Spinner = findViewById(R.id.spinnerTipoDocumento)
        val tilDocumento: TextInputLayout = findViewById(R.id.tilDocumento)
        val tietDocumento: TextInputEditText = findViewById(R.id.tietDocumento)
        val tilNombre: TextInputLayout = findViewById(R.id.tilNombre)
        val tietNombre: TextInputEditText = findViewById(R.id.tietNombre)

        // Inicializar los componentes de la vista para el segundo set de campos
        val spinnerTipoDocumento2: Spinner = findViewById(R.id.spinnerTipoDocumento2)
        val tilDocumento2: TextInputLayout = findViewById(R.id.tilDocumento2)
        val tietDocumento2: TextInputEditText = findViewById(R.id.tietDocumento2)
        val tilNombre2: TextInputLayout = findViewById(R.id.tilNombre2)
        val tietNombre2: TextInputEditText = findViewById(R.id.tietNombre2)

        // Asumiendo que ya tienes un array llamado tipos_documento en strings.xml
        val adapter = ArrayAdapter.createFromResource(
            this, R.array.tipos_documento, android.R.layout.simple_spinner_item
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        // Set adapter to both spinners
        spinnerTipoDocumento.adapter = adapter
        spinnerTipoDocumento2.adapter = adapter

        // Variable para controlar la longitud máxima permitida
        var maxLength = 0

        // Función común para gestionar el spinner y el TextInputLayout correspondiente
        fun setupSpinnerAndTextInput(
            spinner: Spinner, tilDocumento: TextInputLayout, tietDocumento: TextInputEditText
        ) {
            spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parentView: AdapterView<*>?, selectedItemView: View?, position: Int, id: Long
                ) {
                    if (position != 0) {
                        tilDocumento.isEnabled = true
                        // Establecer la longitud máxima de acuerdo con la opción seleccionada
                        when (position) {
                            1 -> { // DNI
                                maxLength = 11
                                tietDocumento.filters = arrayOf(android.text.InputFilter.LengthFilter(maxLength))
                            }
                            2 -> { // RUC
                                maxLength = 8
                                tietDocumento.filters = arrayOf(android.text.InputFilter.LengthFilter(maxLength))
                            }
                        }
                    } else {
                        tilDocumento.isEnabled = false
                        tietDocumento.text = null
                    }
                }

                override fun onNothingSelected(parentView: AdapterView<*>?) {
                    tilDocumento.isEnabled = false
                }
            }

            // Listener para validar la longitud mientras el usuario escribe
            tietDocumento.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(charSequence: CharSequence?, start: Int, count: Int, after: Int) {}

                override fun onTextChanged(charSequence: CharSequence?, start: Int, before: Int, count: Int) {
                    // Asegurarse de que la longitud no exceda el límite
                    if (charSequence != null && charSequence.length > maxLength) {
                        tietDocumento.setText(charSequence.subSequence(0, maxLength))
                        tietDocumento.setSelection(maxLength)
                    }
                }

                override fun afterTextChanged(editable: Editable?) {}
            })
        }

        // Configurar ambos spinners y sus campos correspondientes
        setupSpinnerAndTextInput(spinnerTipoDocumento, tilDocumento, tietDocumento)
        setupSpinnerAndTextInput(spinnerTipoDocumento2, tilDocumento2, tietDocumento2)

    }
}


