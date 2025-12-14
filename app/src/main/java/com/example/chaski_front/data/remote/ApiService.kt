package com.example.chaski_front.data.remote

import com.example.chaski_front.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ============= AUTENTICACIÓN Y USUARIOS =============
    @POST("api/usuarios/registro")
    suspend fun registro(@Body request: RegistroRequest): Response<Usuario>

    @POST("api/usuarios/login")
    suspend fun login(@Body request: LoginRequest): Response<Usuario>

    @GET("api/usuarios/{id}")
    suspend fun getUsuario(@Path("id") id: Int): Response<Usuario>

    @PUT("api/usuarios/{id}")
    suspend fun actualizarUsuario(
        @Path("id") id: Int,
        @Body usuario: Usuario
    ): Response<Usuario>

    @POST("api/usuarios/validar-credenciales")
    suspend fun validarCredenciales(@Body request: LoginRequest): Response<Usuario>

    // ============= DIRECCIONES =============
    @POST("api/direcciones")
    suspend fun crearDireccion(@Body direccion: DireccionRequest): Response<Direccion>

    @GET("api/direcciones/usuario/{usuarioId}")
    suspend fun getDireccionesUsuario(@Path("usuarioId") usuarioId: Int): Response<List<Direccion>>

    @GET("api/direcciones/{id}")
    suspend fun getDireccion(@Path("id") id: Int): Response<Direccion>

    @PUT("api/direcciones/{id}")
    suspend fun actualizarDireccion(
        @Path("id") id: Int,
        @Body direccion: DireccionRequest
    ): Response<Direccion>

    @DELETE("api/direcciones/{id}")
    suspend fun eliminarDireccion(@Path("id") id: Int): Response<Unit>

    // ============= RESTAURANTES =============
    @GET("api/restaurantes")
    suspend fun getRestaurantes(): Response<List<Restaurante>>

    @GET("api/restaurantes/{id}")
    suspend fun getRestaurante(@Path("id") id: Int): Response<Restaurante>

    @GET("api/restaurantes/buscar")
    suspend fun buscarRestaurantes(@Query("nombre") nombre: String): Response<List<Restaurante>>

    @GET("api/restaurantes/filtrar/disponibilidad")
    suspend fun filtrarPorDisponibilidad(@Query("estaAbierto") estaAbierto: Boolean): Response<List<Restaurante>>

    @GET("api/restaurantes/filtrar/categoria/{categoriaId}")
    suspend fun filtrarPorCategoria(@Path("categoriaId") categoriaId: Int): Response<List<Restaurante>>

    @GET("api/restaurantes/filtrar/calificacion")
    suspend fun filtrarPorCalificacion(@Query("calificacionMinima") calificacionMinima: Double): Response<List<Restaurante>>

    @GET("api/restaurantes/filtrar/tiempo-espera")
    suspend fun filtrarPorTiempoEspera(@Query("tiempoMaximo") tiempoMaximo: Int): Response<List<Restaurante>>

    // ============= PRODUCTOS =============
    @GET("api/productos/restaurante/{restauranteId}")
    suspend fun getProductosRestaurante(@Path("restauranteId") restauranteId: Int): Response<List<Producto>>

    @GET("api/productos/restaurante/{restauranteId}/disponibles")
    suspend fun getProductosDisponibles(@Path("restauranteId") restauranteId: Int): Response<List<Producto>>

    @GET("api/productos/{id}")
    suspend fun getProducto(@Path("id") id: Int): Response<Producto>

    // ============= PEDIDOS =============
    @POST("api/pedidos")
    suspend fun crearPedido(@Body pedido: PedidoRequest): Response<Pedido>

    @GET("api/pedidos/usuario/{usuarioId}")
    suspend fun getPedidosUsuario(@Path("usuarioId") usuarioId: Int): Response<List<Pedido>>

    @GET("api/pedidos/{id}")
    suspend fun getPedido(@Path("id") id: Int): Response<Pedido>

    @PUT("api/pedidos/{id}/estado")
    suspend fun actualizarEstadoPedido(
        @Path("id") id: Int,
        @Query("estado") estado: String
    ): Response<Pedido>

    @PUT("api/pedidos/{id}/cancelar")
    suspend fun cancelarPedido(@Path("id") id: Int): Response<Pedido>

    @GET("api/pedidos/estado/{estado}")
    suspend fun getPedidosPorEstado(@Path("estado") estado: String): Response<List<Pedido>>

    // ============= PAGOS =============
    @POST("api/pagos")
    suspend fun crearPago(@Body pago: PagoRequest): Response<Pago>

    @POST("api/pagos/{id}/confirmar")
    suspend fun confirmarPago(@Path("id") id: Int): Response<Pago>

    @POST("api/pagos/{id}/marcar-fallido")
    suspend fun marcarPagoFallido(@Path("id") id: Int): Response<Pago>

    @GET("api/pagos/pedido/{pedidoId}")
    suspend fun getPagoPedido(@Path("pedidoId") pedidoId: Int): Response<Pago>

    @GET("api/pagos/{id}/client-secret")
    suspend fun getClientSecret(@Path("id") id: Int): Response<String>
}

