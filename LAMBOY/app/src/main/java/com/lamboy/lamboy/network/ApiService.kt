package com.lamboy.lamboy.network

import com.lamboy.lamboy.model.ApiResponse
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @FormUrlEncoded
    @POST("api/register")
    suspend fun registerCliente(
        @Field("Nombres") nombres: String,
        @Field("TipoCliente") tipoCliente: String,
        @Field("Domicilio") domicilio: String,
        @Field("Telefono") telefono: String,
        @Field("Correo_Electronico") correo: String,
        @Field("Password") password: String
    ): Response<ApiResponse>
    // Endpoint de login
    @FormUrlEncoded
    @POST("api/login")
    suspend fun loginCliente(
        @Field("Correo_Electronico") correo: String,
        @Field("Password") password: String
    ): Response<ApiResponse>
}
