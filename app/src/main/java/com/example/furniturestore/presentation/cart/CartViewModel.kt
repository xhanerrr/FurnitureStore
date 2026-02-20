package com.example.furniturestore.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.furniturestore.domain.model.CartProduct
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CartViewModel : ViewModel() {

    private val firestore = FirebaseFirestore.getInstance()

    private val _cartProducts = MutableStateFlow<List<CartProduct>>(emptyList())
    val cartProducts: StateFlow<List<CartProduct>> = _cartProducts

    private val _totalPrice = MutableStateFlow(0.0)
    val totalPrice: StateFlow<Double> = _totalPrice

    private val _isBuyNowEnabled = MutableStateFlow(false)
    val isBuyNowEnabled: StateFlow<Boolean> = _isBuyNowEnabled

    fun loadCartProducts(userId: String) {
        firestore.collection("carts")
            .document(userId)
            .collection("products")
            .addSnapshotListener { snapshot, _ ->
                if (snapshot == null) return@addSnapshotListener

                val items = snapshot.documents.map {
                    it.toObject(CartProduct::class.java)!!.copy(documentId = it.id)
                }

                _cartProducts.value = items
                _totalPrice.value = items.sumOf { it.price * it.quantity }
                _isBuyNowEnabled.value = items.isNotEmpty()
            }
    }

    fun buildOrderMessage(): String {
        return buildString {
            append("Hola, quiero comprar:\n\n")
            cartProducts.value.forEach {
                append("- ${it.name} x${it.quantity} = S/ ${it.price * it.quantity}\n")
            }
            append("\nTotal: S/ ${totalPrice.value}")
        }
    }

    fun increaseQuantity(userId: String, item: CartProduct) {
        firestore.collection("carts")
            .document(userId)
            .collection("products")
            .document(item.documentId)
            .update("quantity", item.quantity + 1)
    }

    fun decreaseQuantity(userId: String, item: CartProduct) {
        if (item.quantity <= 1) return
        firestore.collection("carts")
            .document(userId)
            .collection("products")
            .document(item.documentId)
            .update("quantity", item.quantity - 1)
    }

    fun deleteItem(userId: String, item: CartProduct) {
        firestore.collection("carts")
            .document(userId)
            .collection("products")
            .document(item.documentId)
            .delete()
    }
}
