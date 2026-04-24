package com.lamboy.lamboy.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

import com.lamboy.lamboy.viewmodel.RegisterViewModel

@Composable
fun LoginScreen(navController: NavController, viewModel: RegisterViewModel) {
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo Electrónico") }
        )
        TextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            viewModel.login(correo, password)
            val mensajeResult = viewModel.result ?: ""
            mensaje = mensajeResult
            if (mensajeResult == "Login exitoso") {
                navController.navigate("home")
            }
        }) {
            Text("Iniciar Sesión")
        }


        Spacer(modifier = Modifier.height(8.dp))
        Text(mensaje)

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("register") }) {
            Text("Ir a Registro")
        }
    }
}
