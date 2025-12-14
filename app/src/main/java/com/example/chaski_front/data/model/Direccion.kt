package com.example.chaski_front.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Direccion(
    val id: Int,
    val usuarioId: Int,
    val etiqueta: String,
    val direccion: String,
    val referencia: String?,
    val latitud: Double?,
    val longitud: Double?,
    val esPredeterminada: Boolean = false
) : Parcelable

data class DireccionRequest(
    val usuarioId: Int,
    val etiqueta: String,
    val direccion: String,
    val referencia: String?,
    val latitud: Double?,
    val longitud: Double?,
    val esPredeterminada: Boolean = false
)

