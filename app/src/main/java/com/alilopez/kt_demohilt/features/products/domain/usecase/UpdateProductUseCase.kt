package com.alilopez.kt_demohilt.features.products.domain.usecase

import com.alilopez.kt_demohilt.features.products.data.datasource.remote.model.CreateProductRequest
import com.alilopez.kt_demohilt.features.products.domain.entities.Product
import com.alilopez.kt_demohilt.features.products.domain.repositories.IProductRepository
import javax.inject.Inject

class UpdateProductUseCase @Inject constructor(private val repository: IProductRepository) {
    suspend operator fun invoke(
        token: String,
        id: Int,
        request: CreateProductRequest,
        imageBytes: ByteArray? = null
    ): Result<Product> {
        return try {
            val product = repository.updateProduct(token, id, request, imageBytes)
            Result.success(product)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}