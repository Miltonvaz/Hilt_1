package com.alilopez.kt_demohilt.features.products.domain.repositories

import com.alilopez.kt_demohilt.features.products.data.datasource.remote.model.CreateProductRequest
import com.alilopez.kt_demohilt.features.products.domain.entities.Product

interface IProductRepository {
    suspend fun getProducts(token: String): List<Product>
    suspend fun getProductById(token: String, id: Int): Product

    suspend fun createProduct(
        token: String,
        request: CreateProductRequest,
        imageBytes: ByteArray?
    ): Product

    suspend fun updateProduct(
        token: String,
        id: Int,
        request: CreateProductRequest,
        imageBytes: ByteArray?
    ): Product
    suspend fun deleteProduct(token: String, id: Int)
}