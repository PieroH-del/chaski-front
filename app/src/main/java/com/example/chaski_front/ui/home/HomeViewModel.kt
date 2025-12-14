package com.example.chaski_front.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.chaski_front.data.model.Restaurante
import com.example.chaski_front.data.remote.RetrofitClient
import com.example.chaski_front.data.repository.RestauranteRepository
import com.example.chaski_front.utils.Resource
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = RestauranteRepository(RetrofitClient.apiService)

    private val _restaurantes = MutableLiveData<Resource<List<Restaurante>>>()
    val restaurantes: LiveData<Resource<List<Restaurante>>> = _restaurantes

    private val _searchQuery = MutableLiveData("")
    val searchQuery: LiveData<String> = _searchQuery

    init {
        cargarRestaurantes()
    }

    fun cargarRestaurantes() {
        viewModelScope.launch {
            _restaurantes.value = Resource.Loading()
            _restaurantes.value = repository.getRestaurantes()
        }
    }

    fun buscarRestaurantes(nombre: String) {
        _searchQuery.value = nombre
        if (nombre.isEmpty()) {
            cargarRestaurantes()
            return
        }

        viewModelScope.launch {
            _restaurantes.value = Resource.Loading()
            _restaurantes.value = repository.buscarRestaurantes(nombre)
        }
    }

    fun filtrarPorCategoria(categoriaId: Int) {
        viewModelScope.launch {
            _restaurantes.value = Resource.Loading()
            _restaurantes.value = repository.filtrarPorCategoria(categoriaId)
        }
    }
}

