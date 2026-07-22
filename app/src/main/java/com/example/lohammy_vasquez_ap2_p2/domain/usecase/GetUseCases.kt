package com.example.lohammy_vasquez_ap2_p2.domain.usecase

import com.example.lohammy_vasquez_ap2_p2.domain.repository.Repository
import javax.inject.Inject

class GetUseCases @Inject constructor(
    private val repository: Repository
) {
    suspend operator fun invoke()=repository.Get()
}

class GetDetailUseCase @Inject constructor(
    private val repository: Repository
){
    suspend operator fun invoke(id: Int)=repository.GetDetail(id)
}