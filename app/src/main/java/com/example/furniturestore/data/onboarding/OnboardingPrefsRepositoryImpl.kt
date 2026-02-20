package com.example.furniturestore.data.onboarding

import com.example.furniturestore.core.datastore.OnboardingPreferences
import com.example.furniturestore.domain.repository.onboarding.OnboardingPrefsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OnboardingPrefsRepositoryImpl @Inject constructor(
    private val prefs: OnboardingPreferences
) : OnboardingPrefsRepository {

    override val onboardingSeen: Flow<Boolean> =
        prefs.onboardingSeen

    override suspend fun markSeen() {
        prefs.setOnboardingSeen()
    }
}
