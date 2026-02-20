package com.example.furniturestore.data.product.mapper

import com.example.furniturestore.data.product.model.ProductDto
import com.example.furniturestore.data.product.model.VariantDto
import com.example.furniturestore.domain.model.Product
import com.example.furniturestore.domain.model.Variant

fun ProductDto.toDomain(id: String) = Product(
    id = id,
    name = name.orEmpty(),
    description = description.orEmpty(),
    price = price ?: 0.0,
    discountPrice = discountPrice,
    stock = stock ?: 0,
    category = category.orEmpty(),
    tags = tags ?: emptyList(),
    imageUrl = imageUrl.orEmpty(),
    images = images ?: emptyList(),
    variants = variants?.map { it.toDomain() } ?: emptyList(),
    timestamp = timestamp ?: 0L
)

fun VariantDto.toDomain() = Variant(
    colorName = colorName.orEmpty(),
    colorHex = colorHex.orEmpty(),
    images = images ?: emptyList(),
    price = price,
    stock = stock
)

