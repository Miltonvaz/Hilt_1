package com.alilopez.kt_demohilt.features.products.domain.usecase

import com.alilopez.kt_demohilt.features.products.domain.entities.Product
import com.alilopez.kt_demohilt.features.products.domain.repositories.IProductRepository
import javax.inject.Inject

class GetProductByIdUseCase @Inject constructor(
    private val repository: IProductRepository
) {
    suspend operator fun invoke(token: String, id: Int): Result<Product> {
        return try {
            val product = repository.getProductById(token, id)
            Result.success(product)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}