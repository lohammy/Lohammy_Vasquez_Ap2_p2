package com.example.lohammy_vasquez_ap2_p2.domain.repository

import com.example.lohammy_vasquez_ap2_p2.data.remote.Resource
import com.example.lohammy_vasquez_ap2_p2.data.remote.X
import kotlinx.coroutines.flow.Flow

interface Repository {

    suspend fun Get(): Flow<Resource<List<X>>>

    suspend fun GetDetail(id: Int): Flow<Resource<X>>
}