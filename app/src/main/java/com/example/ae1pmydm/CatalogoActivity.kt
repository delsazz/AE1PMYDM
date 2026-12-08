package com.example.ae1pmydm
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
class CatalogoActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalogo)
        val logo = findViewById<ImageView>(R.id.imgLogo)
        verLogo(logo)
        val botonMoviles = findViewById<Button>(R.id.botonMoviles)
        val botonOrdenadores = findViewById<Button>(R.id.botonOrdenadores)
        val botonAccesorios = findViewById<Button>(R.id.botonAccesorios)

        // Crear los botones para cada categoría del catálogo
        botonMoviles.setOnClickListener {
            verProductosPorCategoria("Móviles")
        }
        botonOrdenadores.setOnClickListener {
            verProductosPorCategoria("Ordenadores")
        }
        botonAccesorios.setOnClickListener {
            verProductosPorCategoria("Accesorios")
        }
    }

    // Función para ver los productos por categoría
    private fun verProductosPorCategoria(categoria: String) {
        val intent = Intent(this,ProductosActivity::class.java)
        intent.putExtra("categoria", categoria)
        startActivity(intent)
    }
}