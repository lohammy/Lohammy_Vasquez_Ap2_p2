package com.example.lohammy_vasquez_ap2_p2.domain.model

data class Gasto(
    val gastoId: Int = 0,
    val fecha: String = "",
    val suplidor: String = "",
    val ncf: String? = null,
    val itbis: Double = 0.0,
    val monto: Double = 0.0
)
