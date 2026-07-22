package com.example.lohammy_vasquez_ap2_p2.mapper

import com.example.lohammy_vasquez_ap2_p2.data.remote.dto.GastoRequest
import com.example.lohammy_vasquez_ap2_p2.data.remote.dto.GastoResponse
import com.example.lohammy_vasquez_ap2_p2.domain.model.Gasto

fun GastoResponse.toDomain(): Gasto {
    return Gasto(
        gastoId = gastoId,
        fecha = fecha,
        suplidor = suplidor,
        ncf = ncf,
        itbis = itbis,
        monto = monto
    )
}

fun Gasto.toRequest(): GastoRequest {
    return GastoRequest(
        fecha = fecha,
        suplidor = suplidor,
        ncf = ncf,
        itbis = itbis,
        monto = monto
    )
}
