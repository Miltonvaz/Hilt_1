package com.alilopez.kt_demohilt.features.products.presentation.screens.UiState
import com.alilopez.kt_demohilt.features.products.domain.entities.Product

data class ProductFormUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null,
    val currentProduct: Product? = null
)