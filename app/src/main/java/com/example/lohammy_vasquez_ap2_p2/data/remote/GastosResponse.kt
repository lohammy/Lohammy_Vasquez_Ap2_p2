package com.example.lohammy_vasquez_ap2_p2.data.remote

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class GastosResponse(
    val gastoId: Int,
    val fecha: String,
    val suplidor: String,
    val ncf: String?,
    val itbis: Double,
    val monto: Double
)
