package com.example.furniturestore.presentation.store

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.furniturestore.data.favorites.mapper.toFavorite
import com.example.furniturestore.domain.model.Category
import com.example.furniturestore.domain.model.Product
import com.example.furniturestore.domain.usecase.category.GetCategoryListUseCase
import com.example.furniturestore.domain.usecase.favorites.AddFavoriteUseCase
import com.example.furniturestore.domain.usecase.favorites.GetFavoritesUseCase
import com.example.furniturestore.domain.usecase.favorites.RemoveFavoriteUseCase
import com.example.furniturestore.domain.usecase.product.ObserveProductUpdatesUseCase
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StoreViewModel @Inject constructor(
    private val observeProductsUseCase: ObserveProductUpdatesUseCase,
    private val getCategoriesUseCase: GetCategoryListUseCase,
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val addFavoriteUseCase: AddFavoriteUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase
) : ViewModel() {

    private val firestore = FirebaseFirestore.getInstance()

    private val selectedCategoryId = MutableStateFlow<String?>(null)

    private val _uiState = MutableStateFlow(StoreUiState())
    val uiState: StateFlow<StoreUiState> = _uiState.asStateFlow()

    init {
        observeCategories()
        observeProducts()
        observeFavorites()
        loadWhatsappNumber()
    }

    private fun observeCategories() {
        viewModelScope.launch {
            getCategoriesUseCase()
                .map { it.sortedBy(Category::order) }
                .collect { categories ->
                    val currentSelected = selectedCategoryId.value
                    val defaultCategory = categories.firstOrNull()

                    if (currentSelected == null && defaultCategory != null) {
                        selectedCategoryId.value = defaultCategory.id
                    }

                    _uiState.update {
                        it.copy(
                            categories = categories,
                            selectedCategory = selectedCategoryId.value,
                            isLoading = false
                        )
                    }
                }
        }
    }

    private fun observeProducts() {
        viewModelScope.launch {
            observeProductsUseCase()
                .combine(selectedCategoryId.filterNotNull()) { products, categoryId ->
                    products.filter {
                        it.category.equals(selectedCategoryId.value, ignoreCase = true)
                    }

                }
                .collect { filtered ->
                    val featured = filtered.maxByOrNull { it.timestamp }

                    _uiState.update {
                        it.copy(
                            products = filtered,
                            featured = featured
                        )
                    }
                }
        }
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            getFavoritesUseCase().collect { favorites ->
                _uiState.update {
                    it.copy(
                        favoriteIds = favorites.map { it.id }.toSet()
                    )
                }
            }
        }
    }

    fun selectCategory(categoryId: String) {
        selectedCategoryId.value = categoryId
        _uiState.update {
            it.copy(selectedCategory = categoryId)
        }
    }

    fun onFavoriteClicked(product: Product) {
        viewModelScope.launch {
            if (uiState.value.favoriteIds.contains(product.id)) {
                removeFavoriteUseCase(product.id)
            } else {
                addFavoriteUseCase(product.toFavorite())
            }
        }
    }

    private fun loadWhatsappNumber() {
        firestore.collection("config")
            .document("business")
            .get()
            .addOnSuccessListener {
                _uiState.update { state ->
                    state.copy(
                        whatsappNumber = it.getString("whatsappNumber")
                    )
                }
            }
    }
}
