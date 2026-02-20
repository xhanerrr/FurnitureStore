package com.example.furniturestore.domain.usecase.favorites

import com.example.furniturestore.domain.repository.favorites.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class IsFavoriteUseCase @Inject constructor(
    private val repo: FavoritesRepository
) {
    operator fun invoke(id: String) = repo.isFavorite(id)
}

