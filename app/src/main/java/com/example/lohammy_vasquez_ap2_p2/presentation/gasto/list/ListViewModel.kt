package com.example.lohammy_vasquez_ap2_p2.presentation.gasto.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lohammy_vasquez_ap2_p2.data.remote.Resource
import com.example.lohammy_vasquez_ap2_p2.domain.usecase.GetGastosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ListViewModel @Inject constructor(
    private val getGastosUseCase: GetGastosUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ListUiState())
    val uiState = _uiState.asStateFlow()

    init {
        getGastos()
    }

    fun getGastos() {
        getGastosUseCase().onEach { result ->
            when (result) {
                is Resource.Loading -> {
                    _uiState.update { it.copy(isLoading = true) }
                }
                is Resource.Success -> {
                    val gastos = result.data ?: emptyList()
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            gastos = gastos,
                            count = gastos.size,
                            totalAmount = gastos.sumOf { g -> g.monto }
                        )
                    }
                }
                is Resource.Error -> {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
            }
        }.launchIn(viewModelScope)
    }

    fun onEvent(event: ListUiEvent) {
        when(event) {
            is ListUiEvent.OnAddGasto -> {}
            is ListUiEvent.OnGastoClick -> {}
        }
    }
}
