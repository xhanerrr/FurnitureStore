package com.example.furniturestore.data.product.model

data class ProductDto(
    val name: String? = null,
    val description: String? = null,
    val price: Double? = null,
    val discountPrice: Double? = null,
    val stock: Int? = null,
    val category: String? = null,
    val tags: List<String>? = null,
    val imageUrl: String? = null,
    val images: List<String>? = null,
    val variants: List<VariantDto>? = null,
    val timestamp: Long? = null
)
