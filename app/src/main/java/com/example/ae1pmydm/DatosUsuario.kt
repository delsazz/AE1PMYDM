package com.example.ae1pmydm
import android.content.Context
class DatosUsuario(context: Context) {
    private val datosUsuario = context.getSharedPreferences("datos_usuario", Context.MODE_PRIVATE)

    // Función pata guardar el usuario
    fun guardarUsuario(nombre: String, correo: String, telefono: String ) {
        val datoUsuario = datosUsuario.edit()
        datoUsuario.putString("nombre", nombre)
        datoUsuario.putString("correo", correo)
        datoUsuario.putString("telefono", telefono)
        datoUsuario.apply()
    }

    // FUnción oara ver el nombre del usuario
    fun verNombre(): String {
        return datosUsuario.getString("nombre", "") ?: ""
    }

    // Función para ver el correo del usuario
    fun verCorreo(): String {
        return datosUsuario.getString("correo", "") ?: ""
    }

    // Función para ver el telefono del usuario
    fun verTelefono(): String {
        return datosUsuario.getString("telefono", "") ?: ""
    }

    // Función para comprobar si hay usuarios registrados
    fun hayUsuarioRegistrado(): Boolean {
        return verNombre().isNotEmpty()
    }
}