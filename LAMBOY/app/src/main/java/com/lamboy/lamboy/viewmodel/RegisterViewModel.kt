package com.lamboy.lamboy.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lamboy.lamboy.model.Cliente
import com.lamboy.lamboy.model.ApiResponse
import com.lamboy.lamboy.network.ApiService
import kotlinx.coroutines.launch
import retrofit2.Response

class RegisterViewModel(private val apiService: ApiService) : ViewModel() {

    var result: String? = null


    fun register(cliente: Cliente) {
        viewModelScope.launch {
            try {
                val response: Response<ApiResponse> = apiService.registerCliente(
                    cliente.nombres,
                    cliente.tipoCliente,
                    cliente.domicilio,
                    cliente.telefono,
                    cliente.correoElectronico,
                    cliente.password
                )
                result = if (response.isSuccessful) {
                    response.body()?.let {
                        if (it.success) "Registro exitoso" else "Error: ${it.error}"
                    } ?: "Error: respuesta vacía"
                } else {
                    "Error: ${response.code()}"
                }
            } catch (e: Exception) {
                result = "Error: ${e.message}"
            }
        }
    }
    // 🔹 Nueva función de login
    fun login(correo: String, password: String) {
        viewModelScope.launch {
            try {
                val response: Response<ApiResponse> = apiService.loginCliente(correo, password)
                result = if (response.isSuccessful) {
                    response.body()?.let {
                        if (it.success) "Login exitoso" else "Error: ${it.error}"
                    } ?: "Error: respuesta vacía"
                } else {
                    "Error: ${response.code()}"
                }
            } catch (e: Exception) {
                result = "Error: ${e.message}"
            }
        }
    }
}
