package com.example.furniturestore.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.furniturestore.core.network.NetworkMonitor
import com.example.furniturestore.domain.usecase.onboarding.GetOnboardingItemsUseCase
import com.example.furniturestore.domain.usecase.onboarding.MarkOnboardingSeenUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val getOnboardingItemsUseCase: GetOnboardingItemsUseCase,
    private val markOnboardingSeenUseCase: MarkOnboardingSeenUseCase,
    private val networkMonitor: NetworkMonitor
) : ViewModel() {

    private val _state =
        MutableStateFlow<OnBoardingViewState>(OnBoardingViewState.Loading)
    val state: StateFlow<OnBoardingViewState> = _state

    private val _events = MutableSharedFlow<OnboardingEvent>()
    val events: SharedFlow<OnboardingEvent> = _events

    init {
        load()
    }

    fun retry() {
        load()
    }

    private fun load() {
        viewModelScope.launch {
            _state.value = OnBoardingViewState.Loading

            if (!networkMonitor.isConnected.first()) {
                _state.value =
                    OnBoardingViewState.Error("No internet connection")
                return@launch
            }

            getOnboardingItemsUseCase()
                .onSuccess {
                    _state.value =
                        OnBoardingViewState.Content(it)
                }
                .onFailure {
                    _state.value =
                        OnBoardingViewState.Error(
                            it.message ?: "Unexpected error"
                        )
                }
        }
    }

    fun onGetStarted() {
        viewModelScope.launch {
            markOnboardingSeenUseCase()
            _events.emit(OnboardingEvent.NavigateToStore)
        }
    }
}
