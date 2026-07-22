package com.example.lohammy_vasquez_ap2_p2.di

import com.example.lohammy_vasquez_ap2_p2.data.remote.GastoApi
import com.example.lohammy_vasquez_ap2_p2.data.remote.remotedatasource.RemoteDataSource
import com.example.lohammy_vasquez_ap2_p2.data.repository.GastoRepositoryImpl
import com.example.lohammy_vasquez_ap2_p2.domain.repository.GastoRepository
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.create
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun provideMoshi(): Moshi {
        return Moshi
            .Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
    }

    @Provides
    @Singleton
    fun provideApi(moshi: Moshi): GastoApi {
        return Retrofit.Builder()
            .baseUrl("https://api-2026-h7eddqgydxc0fmau.eastus2-01.azurewebsites.net/")
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create()
    }

    @Provides
    @Singleton
    fun provideRepository(dataSource: RemoteDataSource): GastoRepository {
        return GastoRepositoryImpl(dataSource)
    }
}
