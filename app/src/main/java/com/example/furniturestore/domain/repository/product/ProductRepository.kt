package com.example.furniturestore.domain.repository.product

import com.example.furniturestore.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun observeProducts(): Flow<List<Product>>
    suspend fun getProductDetail(id: String): Product
}