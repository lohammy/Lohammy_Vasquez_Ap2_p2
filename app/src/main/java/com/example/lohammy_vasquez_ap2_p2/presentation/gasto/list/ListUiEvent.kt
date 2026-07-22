package com.example.lohammy_vasquez_ap2_p2.presentation.gasto.list

sealed class ListUiEvent {
    data object OnAddGasto : ListUiEvent()
    data class OnGastoClick(val gastoId: Int) : ListUiEvent()
}
