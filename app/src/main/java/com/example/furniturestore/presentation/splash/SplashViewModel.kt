package com.example.furniturestore.presentation.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.furniturestore.core.datastore.OnboardingPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val onboardingPrefs: OnboardingPreferences
) : ViewModel() {

    private val _state = MutableStateFlow<SplashViewState>(
        SplashViewState.Progress(0)
    )
    val state: StateFlow<SplashViewState> = _state

    init {
        load()
    }

    private fun load() = viewModelScope.launch {
        for (i in 0..100 step 10) {
            _state.value = SplashViewState.Progress(i)
            delay(120)
        }

        val seen = onboardingPrefs.onboardingSeen.first()
        _state.value = SplashViewState.Navigate(
            if (seen) Destination.STORE else Destination.ONBOARDING
        )
    }
}
