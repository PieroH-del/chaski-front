package com.example.chaski_front.ui.auth

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.chaski_front.data.local.UserPreferences
import com.example.chaski_front.data.model.Usuario
import com.example.chaski_front.data.remote.RetrofitClient
import com.example.chaski_front.data.repository.AuthRepository
import com.example.chaski_front.utils.Resource
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AuthRepository(RetrofitClient.apiService)
    private val userPreferences = UserPreferences.getInstance(application)

    private val _loginResult = MutableLiveData<Resource<Usuario>>()
    val loginResult: LiveData<Resource<Usuario>> = _loginResult

    private val _registroResult = MutableLiveData<Resource<Usuario>>()
    val registroResult: LiveData<Resource<Usuario>> = _registroResult

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _loginResult.value = Resource.Loading()
            val result = repository.login(email, password)
            _loginResult.value = result

            if (result is Resource.Success) {
                result.data?.let { userPreferences.saveUser(it) }
            }
        }
    }

    fun registro(nombre: String, email: String, password: String, telefono: String) {
        viewModelScope.launch {
            _registroResult.value = Resource.Loading()
            val result = repository.registro(nombre, email, password, telefono)
            _registroResult.value = result
        }
    }

    fun isLoggedIn(): Boolean {
        return userPreferences.isLoggedIn()
    }

    fun getCurrentUser(): Usuario? {
        return userPreferences.getUser()
    }

    fun logout() {
        userPreferences.logout()
    }

    // Validaciones
    fun validarEmail(email: String): String? {
        return when {
            email.isEmpty() -> "El email es requerido"
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                "Formato de email inválido"
            else -> null
        }
    }

    fun validarPassword(password: String): String? {
        return when {
            password.isEmpty() -> "La contraseña es requerida"
            password.length < 6 -> "La contraseña debe tener al menos 6 caracteres"
            else -> null
        }
    }

    fun validarNombre(nombre: String): String? {
        return when {
            nombre.isEmpty() -> "El nombre es requerido"
            nombre.length < 3 -> "El nombre debe tener al menos 3 caracteres"
            else -> null
        }
    }

    fun validarTelefono(telefono: String): String? {
        return when {
            telefono.isEmpty() -> "El teléfono es requerido"
            telefono.length < 9 -> "El teléfono debe tener al menos 9 dígitos"
            else -> null
        }
    }

    fun validarConfirmarPassword(password: String, confirmar: String): String? {
        return when {
            confirmar.isEmpty() -> "Confirma tu contraseña"
            password != confirmar -> "Las contraseñas no coinciden"
            else -> null
        }
    }
}

