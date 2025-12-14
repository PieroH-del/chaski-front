package com.example.chaski_front.data.repository

import com.example.chaski_front.data.model.*
import com.example.chaski_front.data.remote.ApiService
import com.example.chaski_front.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PedidoRepository(private val apiService: ApiService) {

    suspend fun crearPedido(pedido: PedidoRequest): Resource<Pedido> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.crearPedido(pedido)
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

    suspend fun getPedidosUsuario(usuarioId: Int): Resource<List<Pedido>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPedidosUsuario(usuarioId)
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

    suspend fun getPedido(id: Int): Resource<Pedido> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getPedido(id)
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

    suspend fun cancelarPedido(id: Int): Resource<Pedido> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.cancelarPedido(id)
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

