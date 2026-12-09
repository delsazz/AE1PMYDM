package com.example.ae1pmydm
object DatosProductos {

    // Crear la lista de productos
    val productos = listOf(
        Producto(
            "iPhone 15",
            "Móviles",
            "Smartphone Apple con pantalla OLED de 6,1 pulgadas y cámara de alta calidad.",
            799.99,
            "img/productos/iphone_15.jpg"
        ),

        Producto(
            "Samsung Galaxy S24",
            "Móviles",
            "Smartphone Samsung con pantalla AMOLED y gran rendimiento.",
            849.99,
            "img/productos/samsung_s24.jpg"
        ),

        Producto(
            "Google Pixel 9",
            "Móviles",
            "Móvil Google con cámara avanzada y funciones inteligentes.",
            699.99,
            "img/productos/google_pixel_9.jpg"
        ),

        Producto(
            "Xiaomi 14",
            "Móviles",
            "Smartphone Xiaomi con pantalla de gran calidad y carga rápida.",
            649.99,
            "img/productos/xiaomi_14.jpg"
        ),

        Producto(
            "OnePlus 12",
            "Móviles",
            "Móvil de alto rendimiento con pantalla AMOLED y batería de larga duración.",
            749.99,
            "img/productos/oneplus_12.jpg"
        ),

        Producto(
            "MacBook Air",
            "Ordenadores",
            "Portátil ligero de Apple ideal para trabajar y estudiar.",
            1199.99,
            "img/productos/macbook_air.jpg"
        ),

        Producto(
            "Dell XPS",
            "Ordenadores",
            "Ordenador portátil con pantalla de alta resolución y gran potencia.",
            1399.99,
            "img/productos/dell_xps.jpg"
        ),

        Producto(
            "HP Pavilion",
            "Ordenadores",
            "Portátil versátil para tareas diarias y entretenimiento.",
            799.99,
            "img/productos/hp_pavilion.jpg"
        ),

        Producto(
            "Lenovo IdeaPad",
            "Ordenadores",
            "Ordenador portátil con buen rendimiento para estudiar y trabajar.",
            649.99,
            "img/productos/lenovo_ideapad.jpg"
        ),

        Producto(
            "ASUS Zenbook",
            "Ordenadores",
            "Portátil compacto con pantalla de gran calidad.",
            1099.99,
            "img/productos/asus_zenbook.jpg"
        ),


        Producto(
            "Auriculares Bluetooth",
            "Accesorios",
            "Auriculares inalámbricos con sonido de alta calidad.",
            79.99,
            "img/productos/auriculares.jpg"
        ),

        Producto(
            "Ratón Gaming",
            "Accesorios",
            "Ratón ergonómico diseñado para videojuegos.",
            39.99,
            "img/productos/raton_gaming.jpg"
        ),

        Producto(
            "Teclado Mecánico",
            "Accesorios",
            "Teclado mecánico con iluminación y teclas resistentes.",
            89.99,
            "img/productos/teclado_mecanico.jpg"
        ),

        Producto(
            "Monitor",
            "Accesorios",
            "Monitor de alta resolución para trabajar y jugar.",
            199.99,
            "img/productos/monitor.jpg"
        ),

        Producto(
            "Altavoz Bluetooth",
            "Accesorios",
            "Altavoz inalámbrico portátil con buena calidad de sonido.",
            59.99,
            "img/productos/altavoz_bluetooth.jpg"
        )
    )

    // Función para buscar productos
    fun buscarProducto(nombre: String): Producto? {
        return productos.find {
            it.nombre == nombre
        }
    }

    // Función para ver productos por catregoria
    fun verProductosPorCategoria(categoria: String): List<Producto> {
        return productos.filter {
            it.categoria == categoria
        }
    }
}