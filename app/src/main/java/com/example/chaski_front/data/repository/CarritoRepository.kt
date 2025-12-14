package com.example.chaski_front.data.repository

import com.example.chaski_front.data.model.Carrito
import com.example.chaski_front.data.model.CarritoItem
import com.example.chaski_front.data.model.Opcion
import com.example.chaski_front.data.model.Producto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CarritoRepository {

    private val _carrito = MutableStateFlow(Carrito())
    val carrito: StateFlow<Carrito> = _carrito.asStateFlow()

    fun agregarProducto(
        producto: Producto,
        cantidad: Int,
        opcionesSeleccionadas: List<Opcion>,
        notasEspeciales: String = ""
    ): Boolean {
        val carritoActual = _carrito.value

        // Verificar si es del mismo restaurante
        if (carritoActual.restauranteId != null &&
            carritoActual.restauranteId != producto.restauranteId) {
            return false // Retorna falso si es de otro restaurante
        }

        // Buscar si ya existe el producto con las mismas opciones
        val itemExistente = carritoActual.items.find { item ->
            item.producto.id == producto.id &&
            item.opcionesSeleccionadas.map { it.id }.sorted() ==
            opcionesSeleccionadas.map { it.id }.sorted()
        }

        if (itemExistente != null) {
            // Si existe, aumentar cantidad
            itemExistente.cantidad += cantidad
        } else {
            // Si no existe, agregar nuevo item
            carritoActual.items.add(
                CarritoItem(
                    producto = producto,
                    cantidad = cantidad,
                    opcionesSeleccionadas = opcionesSeleccionadas,
                    notasEspeciales = notasEspeciales
                )
            )
        }

        carritoActual.restauranteId = producto.restauranteId
        _carrito.value = carritoActual.copy()
        return true
    }

    fun actualizarCantidad(item: CarritoItem, nuevaCantidad: Int) {
        if (nuevaCantidad <= 0) {
            eliminarItem(item)
            return
        }

        val carritoActual = _carrito.value
        val index = carritoActual.items.indexOf(item)
        if (index != -1) {
            carritoActual.items[index].cantidad = nuevaCantidad
            _carrito.value = carritoActual.copy()
        }
    }

    fun eliminarItem(item: CarritoItem) {
        val carritoActual = _carrito.value
        carritoActual.items.remove(item)

        // Si el carrito queda vacío, limpiar el restauranteId
        if (carritoActual.items.isEmpty()) {
            carritoActual.restauranteId = null
        }

        _carrito.value = carritoActual.copy()
    }

    fun limpiarCarrito() {
        _carrito.value = Carrito()
    }

    fun getSubtotal(): Double {
        return _carrito.value.calcularSubtotal()
    }

    fun getCantidadTotal(): Int {
        return _carrito.value.cantidadTotal()
    }
}

