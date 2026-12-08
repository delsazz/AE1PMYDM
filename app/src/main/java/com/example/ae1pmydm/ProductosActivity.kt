package com.example.ae1pmydm
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
class ProductosActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_productos)
        val logo = findViewById<ImageView>(R.id.imgLogo)
        verLogo(logo)
        val categoria = intent.getStringExtra("categoria") ?: ""
        val titulo = findViewById<TextView>(R.id.txtCategoria)
        titulo.text = categoria
        val contenedor = findViewById<LinearLayout>(R.id.contenedorProductos)
        val productos = DatosProductos.verProductosPorCategoria(categoria)
        for(producto in productos) {
            val vista = LayoutInflater.from(this).inflate(R.layout.item_producto, contenedor, false)
            val imagen = vista.findViewById<ImageView>(R.id.imgProducto)
            val nombre = vista.findViewById<TextView>(R.id.txtNombreProducto)
            val precio = vista.findViewById<TextView>(R.id.txtPrecioProducto)
            val boton = vista.findViewById<Button>(R.id.botonVerProducto)
            verImagenProducto(producto.imagen, imagen)
            nombre.text = producto.nombre
            precio.text = "${producto.precio} €"
            boton.setOnClickListener {
                val intent = Intent(this, DetalleProductoActivity::class.java)
                intent.putExtra("producto", producto.nombre)
                startActivity(intent)
            }
            contenedor.addView(vista)
        }
    }
}