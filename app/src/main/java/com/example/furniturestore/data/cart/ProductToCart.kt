package com.example.furniturestore.data.cart

import android.R.attr.category
import com.example.furniturestore.domain.model.CartProduct
import com.example.furniturestore.domain.model.Product

fun Product.toCartProduct(): CartProduct {
    return CartProduct(
        productId = id,
        name = name,
        imageUrl = imageUrl,
        price = discountPrice ?: price,
        quantity = 1,
        variant = "",
        stock = stock,
        category = category
    )
}
