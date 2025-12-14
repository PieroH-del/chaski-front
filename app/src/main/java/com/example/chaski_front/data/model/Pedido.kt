package com.example.chaski_front.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

enum class EstadoPedido {
    PENDIENTE_PAGO,
    CONFIRMADO_TIENDA,
    EN_PREPARACION,
    LISTO_PARA_RECOGER,
    EN_CAMINO,
    ENTREGADO,
    CANCELADO
}

@Parcelize
data class Pedido(
    val id: Int,
    val usuarioId: Int,
    val restauranteId: Int,
    val direccionEntregaId: Int,
    val estado: EstadoPedido,
    val subtotalProductos: Double,
    val costoEnvio: Double,
    val impuestos: Double,
    val totalFinal: Double,
    val notasInstrucciones: String?,
    val fechaCreacion: String,
    val fechaActualizacion: String?,
    val restaurante: Restaurante? = null,
    val direccionEntrega: Direccion? = null,
    val detalles: List<DetallePedido>? = null
) : Parcelable

@Parcelize
data class DetallePedido(
    val id: Int,
    val pedidoId: Int,
    val productoId: Int,
    val cantidad: Int,
    val precioUnitario: Double,
    val subtotal: Double,
    val producto: Producto? = null,
    val opciones: List<OpcionDetallePedido>? = null
) : Parcelable

@Parcelize
data class OpcionDetallePedido(
    val id: Int,
    val detallePedidoId: Int,
    val opcionId: Int,
    val opcion: Opcion? = null
) : Parcelable

data class PedidoRequest(
    val usuarioId: Int,
    val restauranteId: Int,
    val direccionEntregaId: Int,
    val notasInstrucciones: String?,
    val detalles: List<DetallePedidoRequest>
)

data class DetallePedidoRequest(
    val productoId: Int,
    val cantidad: Int,
    val opciones: List<OpcionRequest>
)

data class OpcionRequest(
    val opcionId: Int
)

