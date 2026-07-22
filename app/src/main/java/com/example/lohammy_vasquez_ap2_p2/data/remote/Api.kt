package com.example.lohammy_vasquez_ap2_p2.data.remote

import retrofit2.http.GET
import retrofit2.http.Path

data class X(
    val id: Int,
    val name: String
)

interface XApi {
    @GET("x")
    suspend fun getX(): List<X>

    @GET("x/{id}")
    suspend fun getXDetail(@Path("id") id: Int): X
}
