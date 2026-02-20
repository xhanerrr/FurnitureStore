package com.example.furniturestore.domain.model

data class Product(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val price: Double = 0.0,
    val discountPrice: Double? = null,
    val stock: Int = 0,
    val category: String = "",
    val tags: List<String> = emptyList(),
    val imageUrl: String = "",
    val images: List<String> = emptyList(),
    val variants: List<Variant> = emptyList(),
    val timestamp: Long = 0L,
    val salesCount: Int = 0
)
