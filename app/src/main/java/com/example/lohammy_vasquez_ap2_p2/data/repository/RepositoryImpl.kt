package com.example.lohammy_vasquez_ap2_p2.data.repository

import com.example.lohammy_vasquez_ap2_p2.data.remote.Resource
import com.example.lohammy_vasquez_ap2_p2.data.remote.X
import com.example.lohammy_vasquez_ap2_p2.data.remote.remotedatasource.RemoteDataSource
import com.example.lohammy_vasquez_ap2_p2.domain.repository.Repository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class XRepositoryImp @Inject constructor(
    private val remoteDataSource: RemoteDataSource
): Repository {
    override suspend fun Get(): Flow<Resource<List<X>>> = flow {
        emit(Resource.Loading())
        try {
            val response = remoteDataSource.getX()
            emit(Resource.Success(response))
        } catch (e: HttpException) {
            emit(Resource.Error(e.message ?: "Error de conexión"))
        } catch (_: IOException) {
            emit(Resource.Error("Revisa tu conexión a internet"))
        }
    }

    override suspend fun GetDetail(id: Int): Flow<Resource<X>> = flow {
        emit(Resource.Loading())
        try {
            val response = remoteDataSource.getXDetail(id)
            emit(Resource.Success(response))
        } catch (e: HttpException) {
            emit(Resource.Error(e.message ?: "Error de conexión"))
        } catch (_: IOException) {
            emit(Resource.Error("Revisa tu conexión a internet"))
        }
    }
}
