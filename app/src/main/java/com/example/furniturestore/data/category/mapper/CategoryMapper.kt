package com.example.furniturestore.data.category.mapper

import com.example.furniturestore.data.category.model.CategoryDto
import com.example.furniturestore.domain.model.Category

fun CategoryDto.toDomain(id: String) = Category(
    id = id,
    name = name.orEmpty(),
    iconUrl = iconUrl.orEmpty(),
    order = order ?: 0
)
