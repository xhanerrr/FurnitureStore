package com.example.furniturestore.domain.repository.onboarding

import com.example.furniturestore.domain.model.OnboardingItem

interface OnboardingRepository {
    suspend fun getOnboardingItems(): Result<List<OnboardingItem>>
}

