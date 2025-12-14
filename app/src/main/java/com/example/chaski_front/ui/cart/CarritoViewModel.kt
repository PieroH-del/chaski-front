package com.example.chaski_front.ui.cart

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.asLiveData
import com.example.chaski_front.data.model.CarritoItem
import com.example.chaski_front.data.model.Opcion
import com.example.chaski_front.data.model.Producto
import com.example.chaski_front.data.repository.CarritoRepository

class CarritoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CarritoRepository()

    val carrito = repository.carrito.asLiveData()

    fun agregarProducto(
        producto: Producto,
        cantidad: Int,
        opcionesSeleccionadas: List<Opcion>,
        notasEspeciales: String = ""
    ): Boolean {
        return repository.agregarProducto(producto, cantidad, opcionesSeleccionadas, notasEspeciales)
    }

    fun actualizarCantidad(item: CarritoItem, nuevaCantidad: Int) {
        repository.actualizarCantidad(item, nuevaCantidad)
    }

    fun eliminarItem(item: CarritoItem) {
        repository.eliminarItem(item)
    }

    fun limpiarCarrito() {
        repository.limpiarCarrito()
    }

    fun getSubtotal(): Double {
        return repository.getSubtotal()
    }

    fun getCantidadTotal(): Int {
        return repository.getCantidadTotal()
    }

    fun calcularCostoEnvio(): Double {
        // Lógica de costo de envío - puede ser fijo o variable
        return 5.0
    }

    fun calcularImpuestos(subtotal: Double): Double {
        return subtotal * 0.18 // 18% IGV
    }

    fun calcularTotal(): Double {
        val subtotal = getSubtotal()
        val costoEnvio = calcularCostoEnvio()
        val impuestos = calcularImpuestos(subtotal)
        return subtotal + costoEnvio + impuestos
    }
}

