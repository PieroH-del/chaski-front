package com.example.chaski_front.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Registro : Screen("registro")
    object Home : Screen("home")
    object RestauranteDetalle : Screen("restaurante/{restauranteId}") {
        fun createRoute(restauranteId: Int) = "restaurante/$restauranteId"
    }
    object Carrito : Screen("carrito")
    object Direcciones : Screen("direcciones")
    object AgregarDireccion : Screen("agregar_direccion")
    object Pago : Screen("pago")
    object ConfirmacionPedido : Screen("confirmacion/{pedidoId}") {
        fun createRoute(pedidoId: Int) = "confirmacion/$pedidoId"
    }
    object MisPedidos : Screen("mis_pedidos")
    object DetallePedido : Screen("detalle_pedido/{pedidoId}") {
        fun createRoute(pedidoId: Int) = "detalle_pedido/$pedidoId"
    }
    object Perfil : Screen("perfil")
}

