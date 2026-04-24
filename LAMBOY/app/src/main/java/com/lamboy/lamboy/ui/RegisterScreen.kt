package com.lamboy.lamboy.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lamboy.lamboy.model.Cliente
import com.lamboy.lamboy.viewmodel.RegisterViewModel

@Composable
fun RegisterScreen(viewModel: RegisterViewModel) {
    var nombres by remember { mutableStateOf("") }
    var tipoCliente by remember { mutableStateOf("") }
    var domicilio by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(value = nombres, onValueChange = { nombres = it }, label = { Text("Nombres") })
        TextField(value = tipoCliente, onValueChange = { tipoCliente = it }, label = { Text("Tipo de Cliente") })
        TextField(value = domicilio, onValueChange = { domicilio = it }, label = { Text("Domicilio") })
        TextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Teléfono") })
        TextField(value = correo, onValueChange = { correo = it }, label = { Text("Correo Electrónico") })
        TextField(value = password, onValueChange = { password = it }, label = { Text("Contraseña") })

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val cliente = Cliente(nombres, tipoCliente, domicilio, telefono, correo, password)
            viewModel.register(cliente)
        }) {
            Text("Registrar")
        }

        viewModel.result?.let { Text(it) }
    }
}
