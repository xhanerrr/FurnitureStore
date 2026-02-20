package com.example.furniturestore.presentation.onboarding

sealed class OnboardingEvent {
    data object NavigateToStore : OnboardingEvent()
}
