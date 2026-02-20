package com.example.furniturestore.presentation.store

import com.example.furniturestore.domain.model.Category
import com.example.furniturestore.domain.model.Product

data class StoreUiState(
    val isLoading: Boolean = true,
    val categories: List<Category> = emptyList(),
    val products: List<Product> = emptyList(),
    val featured: Product? = null,
    val favoriteIds: Set<String> = emptySet(),
    val selectedCategory: String? = null,
    val whatsappNumber: String? = null
)
