package com.example.furniturestore.domain.usecase.product

import com.example.furniturestore.domain.model.Product
import com.example.furniturestore.domain.repository.product.ProductRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.first

class GetFeaturedProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): Product? {
        return repository.observeProducts()
            .first()
            .maxByOrNull { it.timestamp }
    }
}

