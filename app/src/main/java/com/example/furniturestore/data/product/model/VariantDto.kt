package com.example.furniturestore.data.product.model

data class VariantDto(
    val colorName: String? = null,
    val colorHex: String? = null,
    val images: List<String>? = null,
    val price: Double? = null,
    val stock: Int? = null
)

