package com.example.lohammy_vasquez_ap2_p2.domain.usecase

import com.example.lohammy_vasquez_ap2_p2.domain.repository.GastoRepository
import javax.inject.Inject

class GetGastosUseCase @Inject constructor(
    private val repository: GastoRepository
) {
    operator fun invoke() = repository.getGastos()
}
