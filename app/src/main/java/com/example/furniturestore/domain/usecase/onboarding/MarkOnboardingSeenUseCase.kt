package com.example.furniturestore.domain.usecase.onboarding

import com.example.furniturestore.domain.repository.onboarding.OnboardingPrefsRepository
import javax.inject.Inject

class MarkOnboardingSeenUseCase @Inject constructor(
    private val repository: OnboardingPrefsRepository
) {
    suspend operator fun invoke() {
        repository.markSeen()
    }
}
