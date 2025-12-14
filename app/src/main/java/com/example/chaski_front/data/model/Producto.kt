package com.example.chaski_front.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Producto(
    val id: Int,
    val restauranteId: Int,
    val nombre: String,
    val descripcion: String?,
    val precio: Double,
    val imagenUrl: String?,
    val disponible: Boolean = true,
    val gruposOpciones: List<GrupoOpciones>? = null
) : Parcelable

@Parcelize
data class GrupoOpciones(
    val id: Int,
    val productoId: Int,
    val nombre: String,
    val esObligatorio: Boolean = false,
    val seleccionMinima: Int = 0,
    val seleccionMaxima: Int = 1,
    val opciones: List<Opcion> = emptyList()
) : Parcelable

@Parcelize
data class Opcion(
    val id: Int,
    val grupoOpcionesId: Int,
    val nombre: String,
    val precioExtra: Double = 0.0
) : Parcelable

