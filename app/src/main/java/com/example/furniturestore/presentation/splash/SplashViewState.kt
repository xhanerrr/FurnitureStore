package com.example.furniturestore.presentation.splash

sealed class SplashViewState {
    data class Progress(val count: Int) : SplashViewState()
    data class Navigate(val destination: Destination) : SplashViewState()
}

enum class Destination {
    ONBOARDING,
    STORE
}
