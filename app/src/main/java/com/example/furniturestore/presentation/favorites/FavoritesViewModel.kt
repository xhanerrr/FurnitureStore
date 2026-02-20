package com.example.furniturestore.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.furniturestore.domain.model.Favorite
import com.example.furniturestore.domain.usecase.favorites.GetFavoritesUseCase
import com.example.furniturestore.core.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val getFavoritesUseCase: GetFavoritesUseCase
) : ViewModel() {

    private val _favoritesState = MutableStateFlow<UiState<List<Favorite>>>(UiState.Loading)
    val favoritesState: StateFlow<UiState<List<Favorite>>> = _favoritesState

    init {
        viewModelScope.launch {
            getFavoritesUseCase()
                .catch { _favoritesState.value = UiState.Error(it.message ?: "") }
                .collect { _favoritesState.value = UiState.Success(it) }
        }
    }
}
