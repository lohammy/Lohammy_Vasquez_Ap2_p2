package com.example.lohammy_vasquez_ap2_p2.presentation.gasto.edit

sealed class EditUiEvent {
    data class SuplidorChanged(val value: String) : EditUiEvent()
    data class NcfChanged(val value: String) : EditUiEvent()
    data class ItbisChanged(val value: String) : EditUiEvent()
    data class MontoChanged(val value: String) : EditUiEvent()
    data object SaveGasto : EditUiEvent()
}
