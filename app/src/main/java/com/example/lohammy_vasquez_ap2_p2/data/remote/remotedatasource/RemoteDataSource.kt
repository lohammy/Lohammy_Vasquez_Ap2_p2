package com.example.lohammy_vasquez_ap2_p2.data.remote.remotedatasource

import com.example.lohammy_vasquez_ap2_p2.data.remote.XApi
import javax.inject.Inject

class RemoteDataSource @Inject constructor(
    private val api: XApi
) {
    suspend fun getX() = api.getX()
    suspend fun getXDetail(id: Int) = api.getXDetail(id)
}
