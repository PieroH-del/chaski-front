package com.example.chaski_front.data.repository

import com.example.chaski_front.data.model.*
import com.example.chaski_front.data.remote.ApiService
import com.example.chaski_front.utils.Resource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AuthRepository(private val apiService: ApiService) {

    suspend fun login(email: String, password: String): Resource<Usuario> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.login(LoginRequest(email, password))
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

    suspend fun registro(
        nombre: String,
        email: String,
        password: String,
        telefono: String
    ): Resource<Usuario> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.registro(
                    RegistroRequest(nombre, email, password, telefono)
                )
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

    suspend fun getUsuario(id: Int): Resource<Usuario> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.getUsuario(id)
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

    suspend fun actualizarUsuario(id: Int, usuario: Usuario): Resource<Usuario> {
        return withContext(Dispatchers.IO) {
            try {
                val response = apiService.actualizarUsuario(id, usuario)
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

