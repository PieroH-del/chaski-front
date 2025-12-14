package com.example.chaski_front.ui.restaurant

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.chaski_front.data.model.Producto
import com.example.chaski_front.data.model.Restaurante
import com.example.chaski_front.utils.Resource
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestauranteScreen(
    restauranteId: Int,
    viewModel: RestauranteViewModel = viewModel(),
    onNavigateBack: () -> Unit,
    onProductoClick: (Producto) -> Unit
) {
    val restaurante by viewModel.restaurante.observeAsState()
    val productos by viewModel.productos.observeAsState()

    LaunchedEffect(restauranteId) {
        viewModel.cargarRestaurante(restauranteId)
        viewModel.cargarProductos(restauranteId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Menú") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Header del restaurante
            item {
                when (val result = restaurante) {
                    is Resource.Success<*> -> {
                        (result.data as? Restaurante)?.let { rest ->
                            RestauranteHeader(restaurante = rest)
                        }
                    }
                    is Resource.Loading<*> -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                    else -> {}
                }
            }

            // Lista de productos
            item {
                Text(
                    text = "Productos",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp)
                )
            }

            when (val result = productos) {
                is Resource.Loading<*> -> {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
                is Resource.Success<*> -> {
                    @Suppress("UNCHECKED_CAST")
                    val lista = (result.data as? List<Producto>) ?: emptyList()
                    items(lista) { producto ->
                        ProductoCard(
                            producto = producto,
                            onClick = { onProductoClick(producto) }
                        )
                    }
                }
                is Resource.Error<*> -> {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(result.message ?: "Error al cargar productos")
                        }
                    }
                }
                else -> {}
            }
        }
    }
}

@Composable
fun RestauranteHeader(restaurante: Restaurante) {
    Column {
        // Imagen
        AsyncImage(
            model = restaurante.imagenUrl ?: "",
            contentDescription = restaurante.nombre,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = ContentScale.Crop
        )

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = restaurante.nombre,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            restaurante.descripcion?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                restaurante.calificacionPromedio?.let { rating ->
                    InfoChip(
                        icon = Icons.Default.Star,
                        text = String.format(Locale.US, "%.1f", rating)
                    )
                }

                restaurante.tiempoEsperaMinutos?.let { tiempo ->
                    InfoChip(
                        icon = Icons.Default.DateRange,
                        text = "$tiempo min"
                    )
                }

                restaurante.costoEnvio?.let { costo ->
                    InfoChip(
                        icon = Icons.AutoMirrored.Filled.Send,
                        text = "S/ ${String.format(Locale.US, "%.2f", costo)}"
                    )
                }
            }
        }

        HorizontalDivider()
    }
}

@Composable
fun InfoChip(icon: androidx.compose.ui.graphics.vector.ImageVector, text: String) {
    Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(text, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun ProductoCard(
    producto: Producto,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(onClick = onClick, enabled = producto.disponible),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Imagen
            AsyncImage(
                model = producto.imagenUrl ?: "",
                contentDescription = producto.nombre,
                modifier = Modifier
                    .size(80.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = producto.nombre,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    producto.descripcion?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "S/ ${String.format(Locale.US, "%.2f", producto.precio)}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    if (!producto.disponible) {
                        Badge(containerColor = MaterialTheme.colorScheme.error) {
                            Text("No disponible")
                        }
                    }
                }
            }
        }
    }
}

