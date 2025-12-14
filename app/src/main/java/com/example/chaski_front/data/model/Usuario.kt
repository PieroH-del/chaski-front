package com.example.chaski_front.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.Date

@Parcelize
data class Usuario(
    val id: Int,
    val nombre: String,
    val email: String,
    val telefono: String?,
    val fechaRegistro: String?,
    val activo: Boolean = true
) : Parcelable

data class LoginRequest(
    val email: String,
    val password: String
)

data class RegistroRequest(
    val nombre: String,
    val email: String,
    val password: String,
    val telefono: String
)

