package com.example.lohammy_vasquez_ap2_p2.data.remote

import com.example.lohammy_vasquez_ap2_p2.domain.model.Gasto

fun GastosResponse.toDomain(): Gasto {
    return Gasto(
        gastoId = gastoId,
        fecha = fecha,
        suplidor = suplidor,
        ncf = ncf,
        itbis = itbis,
        monto = monto
    )
}

fun Gasto.toRequest(): GastosRequest {
    return GastosRequest(
        fecha = fecha,
        suplidor = suplidor,
        ncf = ncf,
        itbis = itbis,
        monto = monto
    )
}
