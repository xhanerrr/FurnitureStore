package com.example.furniturestore.domain.usecase.cart

import com.example.furniturestore.domain.model.CartProduct
import com.example.furniturestore.domain.repository.cart.CartRepository
import javax.inject.Inject

class AddToCartUseCase @Inject constructor(
    private val repository: CartRepository
) {
    suspend operator fun invoke(userId: String, product: CartProduct) {
        repository.addToCart(userId, product)
    }
}
