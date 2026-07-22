package com.example.lohammy_vasquez_ap2_p2.domain.usecase

import com.example.lohammy_vasquez_ap2_p2.data.remote.Resource
import com.example.lohammy_vasquez_ap2_p2.domain.model.Gasto
import com.example.lohammy_vasquez_ap2_p2.domain.repository.GastoRepository
import javax.inject.Inject

class SaveGastoUseCase @Inject constructor(
    private val repository: GastoRepository
) {
    suspend operator fun invoke(gasto: Gasto): Resource<*> {
        return if (gasto.gastoId == 0) {
            repository.saveGasto(gasto)
        } else {
            repository.updateGasto(gasto.gastoId, gasto)
        }
    }
}
