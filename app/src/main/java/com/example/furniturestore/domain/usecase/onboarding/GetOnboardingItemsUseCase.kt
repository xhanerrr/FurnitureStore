package com.example.furniturestore.domain.usecase.onboarding

import com.example.furniturestore.domain.model.OnboardingItem
import com.example.furniturestore.domain.repository.onboarding.OnboardingRepository
import javax.inject.Inject

class GetOnboardingItemsUseCase @Inject constructor(
    private val repository: OnboardingRepository
) {
    suspend operator fun invoke(): Result<List<OnboardingItem>> {
        return repository.getOnboardingItems()
    }
}
