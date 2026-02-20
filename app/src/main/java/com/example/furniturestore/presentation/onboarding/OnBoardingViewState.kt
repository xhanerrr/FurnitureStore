package com.example.furniturestore.presentation.onboarding

import com.example.furniturestore.domain.model.OnboardingItem

sealed class OnBoardingViewState {
    data object Loading : OnBoardingViewState()
    data class Content(val items: List<OnboardingItem>) : OnBoardingViewState()
    data class Error(val message: String) : OnBoardingViewState()
}
