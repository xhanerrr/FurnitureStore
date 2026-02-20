package com.example.furniturestore.domain.model

data class CartProduct(
    val documentId: String = "",
    val productId: String = "",
    val name: String = "",
    val imageUrl: String = "",
    val price: Double = 0.0,
    val quantity: Int = 1,
    val stock: Int = 0,
    val category: String = "",
    val variant: String = ""
)
