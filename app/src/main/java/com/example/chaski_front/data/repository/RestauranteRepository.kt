package com.example.chaski_front.data.repository

import com.example.chaski_front.data.model.Restaurante
import com.example.chaski_front.data.model.Producto
import com.example.chaski_front.data.remote.ApiService
import com.example.chaski_front.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RestauranteRepository(private val apiService: ApiService) {

    suspend fun getRestaurantes(): Resource<List<Restaurante>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getRestaurantes()
                if (response.isSuccessful && response.body() != null) {
                    Resource.Success(response.body()!!)
                } else {
                    Resource.Error("Error: ${response.code()} - ${response.message()}")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Error de conexión")
            }
        }
    }

    suspend fun getRestaurante(id: Int): Resource<Restaurante> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getRestaurante(id)
                if (response.isSuccessful && response.body() != null) {
                    Resource.Success(response.body()!!)
                } else {
                    Resource.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Error de conexión")
            }
        }
    }

    suspend fun buscarRestaurantes(nombre: String): Resource<List<Restaurante>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.buscarRestaurantes(nombre)
                if (response.isSuccessful && response.body() != null) {
                    Resource.Success(response.body()!!)
                } else {
                    Resource.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Error de conexión")
            }
        }
    }

    suspend fun filtrarPorCategoria(categoriaId: Int): Resource<List<Restaurante>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.filtrarPorCategoria(categoriaId)
                if (response.isSuccessful && response.body() != null) {
                    Resource.Success(response.body()!!)
                } else {
                    Resource.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Error de conexión")
            }
        }
    }

    suspend fun getProductosRestaurante(restauranteId: Int): Resource<List<Producto>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getProductosRestaurante(restauranteId)
                if (response.isSuccessful && response.body() != null) {
                    Resource.Success(response.body()!!)
                } else {
                    Resource.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Error de conexión")
            }
        }
    }

    suspend fun getProducto(id: Int): Resource<Producto> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getProducto(id)
                if (response.isSuccessful && response.body() != null) {
                    Resource.Success(response.body()!!)
                } else {
                    Resource.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Error de conexión")
            }
        }
    }
}

