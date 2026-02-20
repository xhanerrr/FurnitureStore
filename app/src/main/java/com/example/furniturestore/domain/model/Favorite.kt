package com.example.furniturestore.domain.model

data class Favorite(
    val id: String = "",
    val name: String = "",
    val imageUrl: String = "",
    val price: Double = 0.0,
    val timestamp: Long = 0L
)
