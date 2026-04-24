package com.lamboy.lamboy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lamboy.lamboy.ui.LoginScreen
import com.lamboy.lamboy.ui.HomeScreen
import com.lamboy.lamboy.ui.RegisterScreen
import com.lamboy.lamboy.viewmodel.RegisterViewModel
import com.lamboy.lamboy.network.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val retrofit = Retrofit.Builder()
            .baseUrl("http://10.0.2.2:8081/Servlet/") // emulador → localhost
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService: ApiService = retrofit.create(ApiService::class.java)
        val viewModel = RegisterViewModel(apiService)

        setContent {
            val navController = rememberNavController()
            NavHost(navController, startDestination = "login") {
                composable(route = "login") { LoginScreen(navController, viewModel) }
                composable(route = "register") { RegisterScreen(viewModel) }
                composable(route = "home") { HomeScreen() }
            } }
    }
}
