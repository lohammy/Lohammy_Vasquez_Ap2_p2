package com.example.lohammy_vasquez_ap2_p2.data.repository

import com.example.lohammy_vasquez_ap2_p2.data.remote.Resource
import com.example.lohammy_vasquez_ap2_p2.data.remote.remotedatasource.RemoteDataSource
import com.example.lohammy_vasquez_ap2_p2.mapper.toDomain
import com.example.lohammy_vasquez_ap2_p2.mapper.toRequest
import com.example.lohammy_vasquez_ap2_p2.domain.model.Gasto
import com.example.lohammy_vasquez_ap2_p2.domain.repository.GastoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GastoRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource
) : GastoRepository {
    override fun getGastos(): Flow<Resource<List<Gasto>>> = flow {
        emit(Resource.Loading())
        try {
            val gastos = remoteDataSource.getGastos().map { it.toDomain() }
            emit(Resource.Success(gastos))
        } catch (e: HttpException) {
            emit(Resource.Error(e.message ?: "Error de red. "))
        } catch (e: IOException) {
            emit(Resource.Error("No se pudo conectar al servidor. Revisa tu conexion a internet."))
        }
    }

    override fun getGasto(id: Int): Flow<Resource<Gasto>> = flow {
        emit(Resource.Loading())
        try {
            val gasto = remoteDataSource.getGasto(id).toDomain()
            emit(Resource.Success(gasto))
        } catch (e: HttpException) {
            emit(Resource.Error(e.message ?: "Error de red inesperado"))
        } catch (e: IOException) {
            emit(Resource.Error("No se pudo conectar al servidor. Revisa tu conexión a internet."))
        }
    }

    override suspend fun saveGasto(gasto: Gasto): Resource<Gasto> {
        return try {
            val result = remoteDataSource.saveGasto(gasto.toRequest()).toDomain()
            Resource.Success(result)
        } catch (e: HttpException) {
            Resource.Error(e.message ?: "Error de red inesperado")
        } catch (e: IOException) {
            Resource.Error("No se pudo conectar al servidor. Revisa tu conexión a internet.")
        }
    }

    override suspend fun updateGasto(id: Int, gasto: Gasto): Resource<Unit> {
        return try {
            remoteDataSource.updateGasto(id, gasto.toRequest())
            Resource.Success(Unit)
        } catch (e: HttpException) {
            Resource.Error(e.message ?: "Error de red.")
        } catch (e: IOException) {
            Resource.Error("No se pudo conectar al servidor. Revisa tu conexion a internet.")
        }
    }
}
