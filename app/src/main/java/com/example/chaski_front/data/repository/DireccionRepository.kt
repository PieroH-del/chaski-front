package com.example.chaski_front.data.repository

import com.example.chaski_front.data.model.Direccion
import com.example.chaski_front.data.model.DireccionRequest
import com.example.chaski_front.data.remote.ApiService
import com.example.chaski_front.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DireccionRepository(private val apiService: ApiService) {

    suspend fun getDireccionesUsuario(usuarioId: Int): Resource<List<Direccion>> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getDireccionesUsuario(usuarioId)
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

    suspend fun crearDireccion(direccion: DireccionRequest): Resource<Direccion> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.crearDireccion(direccion)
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

    suspend fun actualizarDireccion(id: Int, direccion: DireccionRequest): Resource<Direccion> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.actualizarDireccion(id, direccion)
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

    suspend fun eliminarDireccion(id: Int): Resource<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.eliminarDireccion(id)
                if (response.isSuccessful) {
                    Resource.Success(Unit)
                } else {
                    Resource.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Error de conexión")
            }
        }
    }
}

