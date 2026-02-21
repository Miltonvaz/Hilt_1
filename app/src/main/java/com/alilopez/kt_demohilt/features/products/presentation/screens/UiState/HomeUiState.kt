package com.alilopez.kt_demohilt.features.products.presentation.screens.UiState
import com.alilopez.kt_demohilt.features.products.domain.entities.Product

data class HomeUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val error: String? = null
)