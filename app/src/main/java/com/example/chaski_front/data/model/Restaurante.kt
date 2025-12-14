package com.example.chaski_front.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Restaurante(
    val id: Int,
    val nombre: String,
    val descripcion: String?,
    val direccion: String?,
    val telefono: String?,
    val imagenUrl: String?,
    val logoUrl: String?,
    val calificacionPromedio: Double?,
    val tiempoEsperaMinutos: Int?,
    val costoEnvio: Double?,
    val estaAbierto: Boolean = true,
    val categorias: List<Categoria>? = null
) : Parcelable

@Parcelize
data class Categoria(
    val id: Int,
    val nombre: String,
    val descripcion: String?,
    val imagenUrl: String?
) : Parcelable

