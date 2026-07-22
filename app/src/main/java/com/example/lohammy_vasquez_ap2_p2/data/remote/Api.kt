package com.example.lohammy_vasquez_ap2_p2.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface GastoApi {
    @GET("api/Gastos")
    suspend fun getGastos(): List<GastosResponse>

    @GET("api/Gastos/{id}")
    suspend fun getGasto(@Path("id") id: Int): GastosResponse

    @POST("api/Gastos")
    suspend fun saveGasto(@Body gastoDto: GastosRequest): GastosResponse

    @PUT("api/Gastos/{id}")
    suspend fun putGasto(@Path("id") id: Int, @Body gastoDto: GastosRequest): GastosResponse
}
