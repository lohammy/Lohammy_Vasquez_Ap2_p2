package com.example.lohammy_vasquez_ap2_p2.data.remote.remotedatasource

import com.example.lohammy_vasquez_ap2_p2.data.remote.GastoApi
import com.example.lohammy_vasquez_ap2_p2.data.remote.GastosRequest
import javax.inject.Inject

class RemoteDataSource @Inject constructor(
    private val api: GastoApi
) {
    suspend fun getGastos() = api.getGastos()
    suspend fun getGasto(id: Int) = api.getGasto(id)
    suspend fun saveGasto(gastoDto: GastosRequest) = api.saveGasto(gastoDto)
    suspend fun updateGasto(id: Int, gastoDto: GastosRequest) = api.putGasto(id, gastoDto)
}
