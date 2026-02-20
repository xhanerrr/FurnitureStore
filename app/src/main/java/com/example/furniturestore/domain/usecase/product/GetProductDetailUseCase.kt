package com.example.furniturestore.domain.usecase.product

import com.example.furniturestore.domain.model.Product
import com.example.furniturestore.domain.repository.product.ProductRepository
import javax.inject.Inject

class GetProductDetailUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(id: String): Product {
        return repository.getProductDetail(id)
    }
}
