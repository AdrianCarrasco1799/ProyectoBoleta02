package com.example.proyectoboleta

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import kotlin.toString

class DBHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "usuarios.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "usuario"
        private const val COL_ID = "id"
        private const val COL_NOMBRES = "nombres"
        private const val COL_APELLIDOS = "apellidos"
        private const val COL_CORREO = "correo"
        private const val COL_CONTRASEÑA = "contraseña"
        private const val COL_SEXO = "sexo"
        private const val COL_TERMINOS = "aceptaTerminos"
    }

    override fun onCreate(db: SQLiteDatabase?) {
        val createTable = ("CREATE TABLE $TABLE_NAME (" +
                "$COL_ID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "$COL_NOMBRES TEXT," +
                "$COL_APELLIDOS TEXT," +
                "$COL_CORREO TEXT," +
                "$COL_CONTRASEÑA TEXT," +
                "$COL_SEXO TEXT," +
                "$COL_TERMINOS INTEGER)")
        db?.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    // Insertar usuario
    fun insertarUsuario(usuario: Usuario): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COL_NOMBRES, usuario.nombres)
            put(COL_APELLIDOS, usuario.apellidos)
            put(COL_CORREO, usuario.correo)
            put(COL_CONTRASEÑA, usuario.contraseña)
            put(COL_SEXO, usuario.sexo)
            put(COL_TERMINOS, if (usuario.aceptaTerminos) 1 else 0)
        }
        return db.insert(TABLE_NAME, null, values)
    }

    // Validar usuario por correo y contraseña
    fun validarUsuario(correo: String, contraseña: String): Boolean {
        val db = this.readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_NAME WHERE $COL_CORREO = ? AND $COL_CONTRASEÑA = ?",
            arrayOf(correo, contraseña)
        )
        val existe = cursor.moveToFirst()
        cursor.close()
        db.close()
        return existe
    }

    fun obtenerUsuarioPorCorreo(correo: String): Usuario? {
        val db = this.readableDatabase

        // Realizamos la consulta SQL con el correo como parámetro
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_NAME WHERE $COL_CORREO = ?",
            arrayOf(correo)
        )

        var usuario: Usuario? = null

        // Si encontramos un usuario en la base de datos
        if (cursor.moveToFirst()) {
            // Obtener el índice de cada columna
            val idIndex = cursor.getColumnIndex(COL_ID)
            val nombresIndex = cursor.getColumnIndex(COL_NOMBRES)
            val apellidosIndex = cursor.getColumnIndex(COL_APELLIDOS)
            val correoDbIndex = cursor.getColumnIndex(COL_CORREO)
            val contrasenaIndex = cursor.getColumnIndex(COL_CONTRASEÑA)
            val sexoIndex = cursor.getColumnIndex(COL_SEXO)
            val aceptaTerminosIndex = cursor.getColumnIndex(COL_TERMINOS)

            // Verificar si las columnas existen (esto es opcional, pero es una buena práctica)
            if (idIndex == -1 || nombresIndex == -1 || apellidosIndex == -1 || correoDbIndex == -1 || contrasenaIndex == -1 || sexoIndex == -1 || aceptaTerminosIndex == -1) {
                // Si alguna columna no existe, podemos manejar el error aquí
                cursor.close()
                db.close()
                return null
            }

            // Obtener los valores de las columnas
            val id = cursor.getInt(idIndex)
            val nombres = cursor.getString(nombresIndex)
            val apellidos = cursor.getString(apellidosIndex)
            val correoDb = cursor.getString(correoDbIndex)
            val contrasena = cursor.getString(contrasenaIndex)
            val sexo = cursor.getString(sexoIndex)
            val aceptaTerminos = cursor.getInt(aceptaTerminosIndex) == 1

            // Creamos el objeto Usuario
            usuario = Usuario(id, nombres, apellidos, correoDb, contrasena, sexo, aceptaTerminos)
        }

        cursor.close() // Cerramos el cursor
        db.close() // Cerramos la base de datos

        return usuario
    }



    // Actualizar usuario (en este caso, solo actualizamos la contraseña)
    fun actualizarUsuario(usuario: Usuario): Int {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COL_CONTRASEÑA, usuario.contraseña)
        }

        // Actualizamos la contraseña del usuario usando su id
        return db.update(TABLE_NAME, values, "$COL_ID = ?", arrayOf(usuario.id.toString()))
    }

    //  Método para obtener el nombre de usuario por correo y contraseña
    fun obtenerNombreUsuario(correo: String, clave: String): String? {
        val db = this.readableDatabase
        val cursor = db.rawQuery(
            "SELECT $COL_NOMBRES FROM $TABLE_NAME WHERE $COL_CORREO = ? AND $COL_CONTRASEÑA = ?",
            arrayOf(correo, clave)
        )

        var nombre: String? = null
        if (cursor.moveToFirst()) {
            nombre = cursor.getString(0) // obtiene el valor de "nombres"
        }

        cursor.close()
        db.close()
        return nombre
    }
}