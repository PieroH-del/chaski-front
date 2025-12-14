package com.example.chaski_front.data.model

enum class MetodoPago {
    TARJETA_CREDITO,
    TARJETA_DEBITO,
    YAPE,
    EFECTIVO
}

enum class EstadoPago {
    PENDIENTE,
    COMPLETADO,
    FALLIDO,
    REEMBOLSADO
}

data class Pago(
    val id: Int,
    val pedidoId: Int,
    val monto: Double,
    val metodo: MetodoPago,
    val estado: EstadoPago,
    val referenciaPasarela: String?,
    val fechaCreacion: String
)

data class PagoRequest(
    val pedidoId: Int,
    val monto: Double,
    val metodo: MetodoPago
)

