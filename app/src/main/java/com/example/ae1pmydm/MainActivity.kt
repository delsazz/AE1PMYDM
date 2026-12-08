package com.example.ae1pmydm
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
class MainActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val datosUsuario = DatosUsuario(this)
        if(datosUsuario.hayUsuarioRegistrado()) {
            verCatalogoProductos()
            return
        }
        setContentView(R.layout.activity_main)
        val logo = findViewById<ImageView>(R.id.imgLogo)
        verLogo(logo, true)
        val nombre = findViewById<EditText>(R.id.campoNombre)
        val correo = findViewById<EditText>(R.id.campoCorreo)
        val telefono = findViewById<EditText>(R.id.campoTelefono)
        val boton = findViewById<Button>(R.id.botonRegistro)
        boton.setOnClickListener {
            val nombreUsuario = nombre.text.toString().trim()
            val correoUsuario = correo.text.toString().trim()
            val telefonoUsuario = telefono.text.toString().trim()
            if(nombreUsuario.isEmpty()) {
                nombre.error = "Introduce tu nombre"
            } else if(!Patterns.EMAIL_ADDRESS.matcher(correoUsuario).matches()) {
                correo.error = "Introduce un correo válido"
            } else if(telefonoUsuario.length < 9) {
                telefono.error = "Introduce un teléfono válido"
            } else {
                datosUsuario.guardarUsuario( nombreUsuario,correoUsuario,telefonoUsuario)
                Toast.makeText(this,"Registro realizado correctamente",Toast.LENGTH_SHORT ).show()
                verCatalogoProductos()
            }
        }
    }

    // Fución para ver el catálogo de productos
    private fun verCatalogoProductos() {
        val intent = android.content.Intent(this, CatalogoActivity::class.java)
        startActivity(intent)
        finish()
    }
}