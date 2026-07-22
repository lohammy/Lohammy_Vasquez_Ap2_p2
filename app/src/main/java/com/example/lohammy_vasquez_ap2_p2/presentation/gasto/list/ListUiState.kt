package com.example.lohammy_vasquez_ap2_p2.presentation.gasto.list

import com.example.lohammy_vasquez_ap2_p2.domain.model.Gasto

data class ListUiState(
    val isLoading: Boolean = false,
    val gastos: List<Gasto> = emptyList(),
    val error: String? = null,
    val count: Int = 0,
    val totalAmount: Double = 0.0
)
