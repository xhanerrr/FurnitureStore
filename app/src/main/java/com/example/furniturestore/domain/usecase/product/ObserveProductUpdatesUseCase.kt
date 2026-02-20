package com.example.furniturestore.domain.usecase.product

import com.example.furniturestore.domain.model.Product
import com.example.furniturestore.domain.repository.product.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveProductUpdatesUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    operator fun invoke(): Flow<List<Product>> {
        return repository.observeProducts()
    }
}
