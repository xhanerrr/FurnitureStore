package com.example.furniturestore.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.furniturestore.data.favorites.mapper.toFavorite
import com.example.furniturestore.domain.model.CartProduct
import com.example.furniturestore.domain.model.Product
import com.example.furniturestore.domain.usecase.cart.AddToCartUseCase
import com.example.furniturestore.domain.usecase.favorites.AddFavoriteUseCase
import com.example.furniturestore.domain.usecase.favorites.IsFavoriteUseCase
import com.example.furniturestore.domain.usecase.favorites.RemoveFavoriteUseCase
import com.example.furniturestore.domain.usecase.product.GetProductDetailUseCase
import com.example.furniturestore.core.common.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val getProductDetail: GetProductDetailUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase,
    private val addFavoriteUseCase: AddFavoriteUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase,
    private val addToCartUseCase: AddToCartUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Product>>(UiState.Loading)
    val uiState: StateFlow<UiState<Product>> = _uiState

    private val _selectedVariant = MutableStateFlow(0)
    val selectedVariant: StateFlow<Int> = _selectedVariant

    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite

    private var currentProduct: Product? = null

    fun loadProduct(id: String) {
        observeFavorite(id)
        viewModelScope.launch {
            runCatching { getProductDetail(id) }
                .onSuccess {
                    currentProduct = it
                    _uiState.value = UiState.Success(it)
                }
                .onFailure {
                    _uiState.value = UiState.Error(it.message ?: "Error")
                }
        }
    }

    private fun observeFavorite(id: String) {
        viewModelScope.launch {
            isFavoriteUseCase(id).collect {
                _isFavorite.value = it
            }
        }
    }

    fun selectVariant(index: Int) {
        _selectedVariant.value = index
    }

    fun toggleFavorite() {
        currentProduct?.let {
            viewModelScope.launch {
                if (_isFavorite.value) removeFavoriteUseCase(it.id)
                else addFavoriteUseCase(it.toFavorite())
            }
        }
    }

    fun addToCart(userId: String) {
        val product = currentProduct ?: return
        val variantIndex = _selectedVariant.value
        val variant = product.variants.getOrNull(variantIndex)

        val finalPrice = variant?.price ?: product.price
        val finalImage =
            variant?.images?.firstOrNull()
                ?: product.images.firstOrNull().orEmpty()

        val cartProduct = CartProduct(
            productId = product.id,
            name = product.name,
            imageUrl = finalImage,
            price = finalPrice,
            quantity = 1,
            stock = variant?.stock ?: product.stock,
            category = product.category,
            variant = variant?.colorName.orEmpty()
        )

        viewModelScope.launch {
            addToCartUseCase(userId, cartProduct)
        }
    }
}
