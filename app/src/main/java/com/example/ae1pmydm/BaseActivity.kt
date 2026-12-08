package com.example.ae1pmydm
import android.app.Activity
import android.graphics.BitmapFactory
import android.widget.ImageView
import android.view.ViewGroup
open class BaseActivity : Activity() {

    // Función para ver el logo
    protected fun verLogo(imagen: ImageView, grande: Boolean = false) {
        try {
            val archivo = assets.open("img/techmarket.jpg")
            val bitmap = BitmapFactory.decodeStream(archivo)
            imagen.setImageBitmap(bitmap)
            archivo.close()
            imagen.adjustViewBounds = true
            imagen.scaleType = ImageView.ScaleType.FIT_CENTER
            val altura = if(grande) {
                190
            } else {
                85
            }
            val parametros = imagen.layoutParams
            parametros.height = (altura * resources.displayMetrics.density).toInt()
            imagen.layoutParams = parametros
        } catch(e: Exception) {
            imagen.setImageResource(android.R.drawable.ic_menu_report_image)
        }
    }

    // Función para ver la imagen de cada producto
    protected fun verImagenProducto( ruta: String, imagen: ImageView) {
        try {
            val archivo = assets.open(ruta)
            val bitmap = BitmapFactory.decodeStream(archivo)
            imagen.setImageBitmap(bitmap)
            archivo.close()
        } catch (e: Exception) {
            imagen.setImageResource(android.R.drawable.ic_menu_report_image)
        }
        imagen.adjustViewBounds = true
        imagen.scaleType = ImageView.ScaleType.FIT_CENTER
    }
}