package com.example.proyectoboleta

data class Usuario(
    var id: Int = 0,
    var nombres: String,
    var apellidos: String,
    var correo: String,
    var contraseña: String,
    var sexo: String,
    var aceptaTerminos: Boolean
)