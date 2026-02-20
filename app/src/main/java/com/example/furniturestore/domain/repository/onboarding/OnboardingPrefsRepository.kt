package com.example.furniturestore.domain.repository.onboarding

import kotlinx.coroutines.flow.Flow

interface OnboardingPrefsRepository {
    val onboardingSeen: Flow<Boolean>
    suspend fun markSeen()
}
