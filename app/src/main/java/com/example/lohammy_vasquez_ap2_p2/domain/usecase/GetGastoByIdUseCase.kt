package com.example.lohammy_vasquez_ap2_p2.domain.usecase

import com.example.lohammy_vasquez_ap2_p2.domain.repository.GastoRepository
import javax.inject.Inject

class GetGastoByIdUseCase @Inject constructor(
    private val repository: GastoRepository
) {
    operator fun invoke(id: Int) = repository.getGasto(id)
}
