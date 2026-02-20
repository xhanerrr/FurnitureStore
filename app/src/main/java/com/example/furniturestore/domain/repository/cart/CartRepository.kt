package com.example.furniturestore.domain.repository.cart

import com.example.furniturestore.domain.model.CartProduct

interface CartRepository {
    suspend fun addToCart(userId: String, product: CartProduct)
}