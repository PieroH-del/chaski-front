package com.example.chaski_front.ui.address

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.chaski_front.data.local.UserPreferences
import com.example.chaski_front.data.model.Direccion
import com.example.chaski_front.data.model.DireccionRequest
import com.example.chaski_front.data.remote.RetrofitClient
import com.example.chaski_front.data.repository.DireccionRepository
import com.example.chaski_front.utils.Resource
import kotlinx.coroutines.launch

class DireccionViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = DireccionRepository(RetrofitClient.apiService)
    private val userPreferences = UserPreferences.getInstance(application)

    private val _direcciones = MutableLiveData<Resource<List<Direccion>>>()
    val direcciones: LiveData<Resource<List<Direccion>>> = _direcciones

    private val _crearDireccionResult = MutableLiveData<Resource<Direccion>>()
    val crearDireccionResult: LiveData<Resource<Direccion>> = _crearDireccionResult

    private val _direccionSeleccionada = MutableLiveData<Direccion?>()
    val direccionSeleccionada: LiveData<Direccion?> = _direccionSeleccionada

    fun cargarDirecciones() {
        val usuario = userPreferences.getUser()
        if (usuario != null) {
            viewModelScope.launch {
                _direcciones.value = Resource.Loading()
                _direcciones.value = repository.getDireccionesUsuario(usuario.id)
            }
        }
    }

    fun crearDireccion(direccion: DireccionRequest) {
        viewModelScope.launch {
            _crearDireccionResult.value = Resource.Loading()
            _crearDireccionResult.value = repository.crearDireccion(direccion)

            if (_crearDireccionResult.value is Resource.Success) {
                cargarDirecciones()
            }
        }
    }

    fun seleccionarDireccion(direccion: Direccion) {
        _direccionSeleccionada.value = direccion
    }

    fun eliminarDireccion(id: Int) {
        viewModelScope.launch {
            val result = repository.eliminarDireccion(id)
            if (result is Resource.Success) {
                cargarDirecciones()
            }
        }
    }
}

