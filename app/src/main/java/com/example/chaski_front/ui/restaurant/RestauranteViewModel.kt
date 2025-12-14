package com.example.chaski_front.ui.restaurant

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.chaski_front.data.model.Producto
import com.example.chaski_front.data.model.Restaurante
import com.example.chaski_front.data.remote.RetrofitClient
import com.example.chaski_front.data.repository.RestauranteRepository
import com.example.chaski_front.utils.Resource
import kotlinx.coroutines.launch

class RestauranteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = RestauranteRepository(RetrofitClient.apiService)

    private val _restaurante = MutableLiveData<Resource<Restaurante>>()
    val restaurante: LiveData<Resource<Restaurante>> = _restaurante

    private val _productos = MutableLiveData<Resource<List<Producto>>>()
    val productos: LiveData<Resource<List<Producto>>> = _productos

    fun cargarRestaurante(id: Int) {
        viewModelScope.launch {
            _restaurante.value = Resource.Loading()
            _restaurante.value = repository.getRestaurante(id)
        }
    }

    fun cargarProductos(restauranteId: Int) {
        viewModelScope.launch {
            _productos.value = Resource.Loading()
            _productos.value = repository.getProductosRestaurante(restauranteId)
        }
    }
}

