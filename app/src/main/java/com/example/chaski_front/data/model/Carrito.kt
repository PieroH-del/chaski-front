package com.example.chaski_front.data.model

// Modelo para el carrito local
data class CarritoItem(
    val producto: Producto,
    var cantidad: Int,
    val opcionesSeleccionadas: List<Opcion> = emptyList(),
    val notasEspeciales: String = ""
) {
    fun calcularPrecio(): Double {
        val precioOpciones = opcionesSeleccionadas.sumOf { it.precioExtra }
        return (producto.precio + precioOpciones) * cantidad
    }
}

data class Carrito(
    val items: MutableList<CarritoItem> = mutableListOf(),
    var restauranteId: Int? = null
) {
    fun calcularSubtotal(): Double {
        return items.sumOf { it.calcularPrecio() }
    }

    fun cantidadTotal(): Int {
        return items.sumOf { it.cantidad }
    }

    fun limpiar() {
        items.clear()
        restauranteId = null
    }
}

