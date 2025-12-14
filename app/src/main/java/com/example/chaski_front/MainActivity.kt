package com.example.chaski_front

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.chaski_front.ui.auth.AuthViewModel
import com.example.chaski_front.ui.auth.LoginScreen
import com.example.chaski_front.ui.auth.RegistroScreen
import com.example.chaski_front.ui.cart.CarritoScreen
import com.example.chaski_front.ui.cart.CarritoViewModel
import com.example.chaski_front.ui.home.HomeScreen
import com.example.chaski_front.ui.navigation.Screen
import com.example.chaski_front.ui.orders.MisPedidosScreen
import com.example.chaski_front.ui.restaurant.RestauranteScreen
import com.example.chaski_front.ui.theme.ChaskifrontTheme

class MainActivity : ComponentActivity() {

    private val authViewModel: AuthViewModel by viewModels()
    private val carritoViewModel: CarritoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ChaskifrontTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ChaskiApp(
                        authViewModel = authViewModel,
                        carritoViewModel = carritoViewModel
                    )
                }
            }
        }
    }
}

@Composable
fun ChaskiApp(
    authViewModel: AuthViewModel,
    carritoViewModel: CarritoViewModel
) {
    val navController = rememberNavController()
    val isLoggedIn = authViewModel.isLoggedIn()
    val startDestination = if (isLoggedIn) Screen.Home.route else Screen.Login.route

    val carrito by carritoViewModel.carrito.observeAsState()
    val cantidadCarrito = carrito?.cantidadTotal() ?: 0

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Autenticación
        composable(Screen.Login.route) {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegistro = {
                    navController.navigate(Screen.Registro.route)
                }
            )
        }

        composable(Screen.Registro.route) {
            RegistroScreen(
                viewModel = authViewModel,
                onRegistroSuccess = {
                    navController.popBackStack()
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // Home
        composable(Screen.Home.route) {
            HomeScreen(
                onRestauranteClick = { restauranteId ->
                    navController.navigate(Screen.RestauranteDetalle.createRoute(restauranteId))
                },
                onCarritoClick = {
                    navController.navigate(Screen.Carrito.route)
                },
                cantidadCarrito = cantidadCarrito
            )
        }

        // Restaurante Detalle
        composable(
            route = Screen.RestauranteDetalle.route,
            arguments = listOf(
                navArgument("restauranteId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val restauranteId = backStackEntry.arguments?.getInt("restauranteId") ?: 0
            RestauranteScreen(
                restauranteId = restauranteId,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onProductoClick = { producto ->
                    // TODO: Mostrar bottom sheet de personalización
                    // Por ahora, agregar directamente al carrito
                    carritoViewModel.agregarProducto(
                        producto = producto,
                        cantidad = 1,
                        opcionesSeleccionadas = emptyList()
                    )
                }
            )
        }

        // Carrito
        composable(Screen.Carrito.route) {
            CarritoScreen(
                viewModel = carritoViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onContinuar = {
                    navController.navigate(Screen.Direcciones.route)
                }
            )
        }

        // Direcciones
        composable(Screen.Direcciones.route) {
            // TODO: Implementar pantalla de direcciones
        }

        // Mis Pedidos
        composable(Screen.MisPedidos.route) {
            MisPedidosScreen(
                onPedidoClick = { pedidoId ->
                    navController.navigate(Screen.DetallePedido.createRoute(pedidoId))
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        // Detalle Pedido
        composable(
            route = Screen.DetallePedido.route,
            arguments = listOf(
                navArgument("pedidoId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val pedidoId = backStackEntry.arguments?.getInt("pedidoId") ?: 0
            // TODO: Implementar pantalla de detalle pedido
        }

        // Perfil
        composable(Screen.Perfil.route) {
            // TODO: Implementar pantalla de perfil
        }
    }
}

