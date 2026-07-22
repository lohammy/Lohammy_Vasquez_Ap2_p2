package com.example.lohammy_vasquez_ap2_p2.presentation.gasto.edit

data class EditUiState(
    val isLoading: Boolean = false,
    val gastoId: Int = 0,
    val fecha: String = "2026-07-22T00:00:00",
    val suplidor: String = "",
    val ncf: String = "",
    val itbis: Double = 0.0,
    val monto: Double = 0.0,
    val errorSuplidor: String? = null,
    val errorMonto: String? = null,
    val success: Boolean = false,
    val errorMessage: String? = null
)
