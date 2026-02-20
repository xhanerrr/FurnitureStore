package com.example.furniturestore.data.onboarding.model

import com.google.firebase.firestore.PropertyName

data class OnboardingItemDto @JvmOverloads constructor(
    @get:PropertyName("title") val title: String = "",
    @get:PropertyName("subtitle") val subtitle: String = "",
    @get:PropertyName("price") val price: String = "",
    @get:PropertyName("imageUrl") val imageUrl: String = ""
)

data class OnboardingDto(
    val items: List<OnboardingItemDto> = emptyList()
)