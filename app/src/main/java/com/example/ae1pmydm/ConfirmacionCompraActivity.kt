package com.example.ae1pmydm
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
class ConfirmacionCompraActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmacion_compra)
        val logo = findViewById<ImageView>(R.id.imgLogo)
        verLogo(logo)
        val idCompra = intent.getStringExtra("identificador" ) ?: ""
        val fecha = intent.getStringExtra("fecha") ?: ""
        val resumen = intent.getStringExtra("resumen" ) ?: ""
        findViewById<TextView>(R.id.txtidCompra).text = idCompra
        findViewById<TextView>(R.id.txtFecha).text = fecha
        findViewById<TextView>(R.id.txtResumen).text = resumen
        val boton = findViewById<Button>(R.id.botonVolverCatalogo)
        boton.setOnClickListener {
            val intent = Intent(this, CatalogoActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}