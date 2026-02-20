package com.example.furniturestore.data.onboarding.mapper

import com.example.furniturestore.data.onboarding.model.OnboardingItemDto
import com.example.furniturestore.domain.model.OnboardingItem

fun OnboardingItemDto.toDomain() = OnboardingItem(
    title = title ?: "",
    subtitle = subtitle ?: "",
    price = price ?: "",
    imageUrl = imageUrl ?: ""
)
