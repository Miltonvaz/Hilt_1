package com.alilopez.kt_demohilt.features.products.di

import com.alilopez.kt_demohilt.core.di.JsonPlaceHolderRetrofit
import com.alilopez.kt_demohilt.core.di.VoltioRetrofit
import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.api.JsonPlaceHolderApi
import com.alilopez.kt_demohilt.features.products.data.datasource.remote.api.ProductApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object ProductNetworkModule {
    @Provides
    @Singleton
    fun provideProductApiService(@VoltioRetrofit retrofit: Retrofit): ProductApiService {
        return retrofit.create(ProductApiService::class.java)
    }
}

