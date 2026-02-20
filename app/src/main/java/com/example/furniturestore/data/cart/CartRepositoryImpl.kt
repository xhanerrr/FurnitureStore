package com.example.furniturestore.data.cart

import com.example.furniturestore.domain.model.CartProduct
import com.example.furniturestore.domain.repository.cart.CartRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class CartRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : CartRepository {

    override suspend fun addToCart(userId: String, product: CartProduct) {
        firestore.collection("carts")
            .document(userId)
            .collection("products")
            .document(product.productId)
            .set(product)
            .await()
    }
}
