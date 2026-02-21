package com.alilopez.kt_demohilt.features.products.di

import com.alilopez.demo.features.jsonplaceholder.data.repositories.PostsRepositoryImpl

import com.alilopez.kt_demohilt.features.products.data.repositories.ProductRepositoryImpl
import com.alilopez.kt_demohilt.features.products.domain.repositories.IProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindPostsRepository(
       producImplement : ProductRepositoryImpl
    ): IProductRepository
}

