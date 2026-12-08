package com.example.ae1pmydm
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
class DetalleProductoActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val nombre = intent.getStringExtra("producto") ?: ""
        val producto = DatosProductos.buscarProducto(nombre)

        // Comprobar si existe el producto
        if(producto == null) {
            finish()
            return
        }
        setContentView(R.layout.activity_detalle_producto)
        val logo = findViewById<ImageView>(R.id.imgLogo)
        verLogo(logo)
        val imagen = findViewById<ImageView>(R.id.imgDetalleProducto)
        verImagenProducto(producto.imagen, imagen)
        findViewById<TextView>(R.id.txtDetalleNombre).text = producto.nombre
        findViewById<TextView>(R.id.txtDetalleCategoria).text = producto.categoria
        findViewById<TextView>(R.id.txtDetalleDescripcion).text = producto.descripcion
        findViewById<TextView>(R.id.txtDetallePrecio).text = "${producto.precio}€"
        val botonComprar = findViewById<Button>(R.id.botonComprar)
        botonComprar.setOnClickListener {
            val intent = Intent(this, CompraActivity::class.java)
            intent.putExtra("producto", producto.nombre)
            startActivity(intent)
        }
        val botonVolver = findViewById<Button>(R.id.botonVolver)
        botonVolver.setOnClickListener {
            finish()
        }
    }
}