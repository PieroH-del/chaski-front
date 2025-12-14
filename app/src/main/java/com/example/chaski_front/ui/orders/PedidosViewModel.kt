package com.example.chaski_front.ui.orders

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.chaski_front.data.local.UserPreferences
import com.example.chaski_front.data.model.Pedido
import com.example.chaski_front.data.model.PedidoRequest
import com.example.chaski_front.data.remote.RetrofitClient
import com.example.chaski_front.data.repository.PedidoRepository
import com.example.chaski_front.utils.Resource
import kotlinx.coroutines.launch

class PedidosViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = PedidoRepository(RetrofitClient.apiService)
    private val userPreferences = UserPreferences.getInstance(application)

    private val _pedidos = MutableLiveData<Resource<List<Pedido>>>()
    val pedidos: LiveData<Resource<List<Pedido>>> = _pedidos

    private val _pedidoDetalle = MutableLiveData<Resource<Pedido>>()
    val pedidoDetalle: LiveData<Resource<Pedido>> = _pedidoDetalle

    private val _crearPedidoResult = MutableLiveData<Resource<Pedido>>()
    val crearPedidoResult: LiveData<Resource<Pedido>> = _crearPedidoResult

    fun cargarPedidosUsuario() {
        val usuario = userPreferences.getUser()
        if (usuario != null) {
            viewModelScope.launch {
                _pedidos.value = Resource.Loading()
                _pedidos.value = repository.getPedidosUsuario(usuario.id)
            }
        }
    }

    fun cargarDetallePedido(pedidoId: Int) {
        viewModelScope.launch {
            _pedidoDetalle.value = Resource.Loading()
            _pedidoDetalle.value = repository.getPedido(pedidoId)
        }
    }

    fun crearPedido(pedido: PedidoRequest) {
        viewModelScope.launch {
            _crearPedidoResult.value = Resource.Loading()
            _crearPedidoResult.value = repository.crearPedido(pedido)
        }
    }

    fun cancelarPedido(pedidoId: Int) {
        viewModelScope.launch {
            val result = repository.cancelarPedido(pedidoId)
            if (result is Resource.Success) {
                cargarPedidosUsuario()
            }
        }
    }
}

