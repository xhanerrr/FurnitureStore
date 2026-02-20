package com.example.furniturestore.data.favorites.mapper

import com.example.furniturestore.domain.model.Favorite
import com.example.furniturestore.domain.model.Product

fun Product.toFavorite(): Favorite {
    return Favorite(
        id = id,
        name = name,
        imageUrl = imageUrl,
        price = price,
        timestamp = System.currentTimeMillis()
    )
}