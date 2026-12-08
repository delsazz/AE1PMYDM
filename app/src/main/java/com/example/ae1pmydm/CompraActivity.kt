package com.example.ae1pmydm
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID
class CompraActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val nombreProducto = intent.getStringExtra("producto") ?: ""
        val producto = DatosProductos.buscarProducto(nombreProducto)

        // Comprobar si hay producto
        if(producto == null) {
            finish()
            return
        }
        setContentView(R.layout.activity_compra)
        val logo = findViewById<ImageView>(R.id.imgLogo)
        verLogo(logo)
        findViewById<TextView>(R.id.txtProductoSeleccionado).text = producto.nombre
        findViewById<TextView>(R.id.txtPrecioUnitario).text = "${producto.precio}€"
        val datosUsuario = DatosUsuario(this)
        val nombre = findViewById<EditText>(R.id.campoNombreCompra)
        val correo = findViewById<EditText>(R.id.campoCorreoCompra)
        val telefono = findViewById<EditText>(R.id.campoTelefonoCompra)
        val direccion = findViewById<EditText>(R.id.campoDireccion)
        val cantidad = findViewById<EditText>(R.id.campoCantidad)
        val pago = findViewById<Spinner>(R.id.spinnerPago)
        val condiciones = findViewById<CheckBox>(R.id.checkCondiciones)
        nombre.setText(datosUsuario.verNombre())
        correo.setText(datosUsuario.verCorreo())
        telefono.setText(datosUsuario.verTelefono())
        val boton = findViewById<Button>(R.id.botonComprar)
        boton.setOnClickListener {
            val nombreUsuario = nombre.text.toString().trim()
            val correoUsuario = correo.text.toString().trim()
            val telefonoUsuario = telefono.text.toString().trim()
            val direccionUsuario = direccion.text.toString().trim()
            val cantidadTexto = cantidad.text.toString().trim()

            // Comprobar los campos del formulario
            if(nombreUsuario.isEmpty()) {
                nombre.error = "Introduce tu nombre"
                return@setOnClickListener
            }
            if(!Patterns.EMAIL_ADDRESS.matcher(correoUsuario).matches()) {
                correo.error = "Introduce un correo válido"
                return@setOnClickListener
            }
            if(telefonoUsuario.length < 9) {
                telefono.error = "Introduce un teléfono válido"
                return@setOnClickListener
            }
            if(direccionUsuario.isEmpty()) {
                direccion.error = "Introduce la dirección"
                return@setOnClickListener
            }
            if(cantidadTexto.isEmpty()) {
                cantidad.error = "Introduce una cantidad"
                return@setOnClickListener
            }
            val unidades = cantidadTexto.toIntOrNull()
            if(unidades == null || unidades <= 0) {
                cantidad.error = "La cantidad debe ser mayor que cero"
                return@setOnClickListener
            }
            if(!condiciones.isChecked) {
                Toast.makeText(this, "Tienes que aceptar las condiciones", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            datosUsuario.guardarUsuario(nombreUsuario, correoUsuario,telefonoUsuario)
            val subtotal = producto.precio * unidades
            val envio = if(subtotal >= 500) {
                0.0
            } else {
                9.99
            }
            val precioCompra = subtotal + envio
            val plazo = if(unidades >= 3) {
                2
            } else {
                5
            }
            val idCompra = UUID.randomUUID().toString().take(8).uppercase()
            val fecha = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(Date())
            val resumen = """
                Cliente: $nombreUsuario
                Producto: ${producto.nombre}
                Cantidad: $unidades
                Precio unitario: ${producto.precio}€
                Subtotal: ${"%.2f".format(subtotal)}€
                Envío: ${"%.2f".format(envio)}€
                Total: ${"%.2f".format(precioCompra)}€
                Método de pago: ${pago.selectedItem}
                Dirección: $direccionUsuario
                Entrega estimada: $plazo días
            """.trimIndent()
            val intent = Intent(this, ConfirmacionCompraActivity::class.java)
            intent.putExtra("identificador", idCompra)
            intent.putExtra("fecha", fecha)
            intent.putExtra("resumen", resumen)
            startActivity(intent)
            finish()
        }
    }
}