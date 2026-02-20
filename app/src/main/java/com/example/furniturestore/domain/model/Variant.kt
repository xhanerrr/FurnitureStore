package com.example.furniturestore.domain.model

data class Variant(
    val colorName: String,
    val colorHex: String,
    val images: List<String>,
    val price: Double?,
    val stock: Int?
)

