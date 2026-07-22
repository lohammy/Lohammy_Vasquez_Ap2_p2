package com.example.lohammy_vasquez_ap2_p2.presentation.gasto.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lohammy_vasquez_ap2_p2.data.remote.Resource
import com.example.lohammy_vasquez_ap2_p2.domain.model.Gasto
import com.example.lohammy_vasquez_ap2_p2.domain.usecase.GetGastoByIdUseCase
import com.example.lohammy_vasquez_ap2_p2.domain.usecase.SaveGastoUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditViewModel @Inject constructor(
    private val getGastoByIdUseCase: GetGastoByIdUseCase,
    private val saveGastoUseCase: SaveGastoUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditUiState())
    val uiState = _uiState.asStateFlow()

    fun onEvent(event: EditUiEvent) {
        when (event) {
            is EditUiEvent.SuplidorChanged -> {
                _uiState.update { it.copy(suplidor = event.value, errorSuplidor = null) }
            }
            is EditUiEvent.NcfChanged -> {
                _uiState.update { it.copy(ncf = event.value) }
            }
            is EditUiEvent.ItbisChanged -> {
                val itbis = event.value.toDoubleOrNull() ?: 0.0
                _uiState.update { it.copy(itbis = itbis) }
            }
            is EditUiEvent.MontoChanged -> {
                val monto = event.value.toDoubleOrNull() ?: 0.0
                _uiState.update { it.copy(monto = monto, errorMonto = null) }
            }
            is EditUiEvent.SaveGasto -> {
                saveGasto()
            }
        }
    }

    fun loadGasto(id: Int) {
        if (id > 0) {
            getGastoByIdUseCase(id).onEach { result ->
                when (result) {
                    is Resource.Loading -> {
                        _uiState.update { it.copy(isLoading = true) }
                    }
                    is Resource.Success -> {
                        result.data?.let { gasto ->
                            _uiState.update {
                                it.copy(
                                    isLoading = false,
                                    gastoId = gasto.gastoId,
                                    fecha = gasto.fecha,
                                    suplidor = gasto.suplidor,
                                    ncf = gasto.ncf ?: "",
                                    itbis = gasto.itbis,
                                    monto = gasto.monto
                                )
                            }
                        }
                    }
                    is Resource.Error -> {
                        _uiState.update { it.copy(isLoading = false, errorMessage = result.message) }
                    }
                }
            }.launchIn(viewModelScope)
        }
    }

    private fun saveGasto() {
        if (!validate()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val gasto = Gasto(
                gastoId = _uiState.value.gastoId,
                fecha = _uiState.value.fecha,
                suplidor = _uiState.value.suplidor,
                ncf = _uiState.value.ncf,
                itbis = _uiState.value.itbis,
                monto = _uiState.value.monto
            )
            val result = saveGastoUseCase(gasto)
            when (result) {
                is Resource.Success -> {
                    _uiState.update { it.copy(isLoading = false, success = true) }
                }
                is Resource.Error -> {
                    _uiState.update { it.copy(isLoading = false, errorMessage = result.message) }
                }
                is Resource.Loading -> {}
            }
        }
    }

    private fun validate(): Boolean {
        var isValid = true
        if (_uiState.value.suplidor.isBlank()) {
            _uiState.update { it.copy(errorSuplidor = "El suplidor es obligatorio") }
            isValid = false
        }
        if (_uiState.value.monto <= 0) {
            _uiState.update { it.copy(errorMonto = "El monto debe ser mayor a 0") }
            isValid = false
        }
        return isValid
    }
}
