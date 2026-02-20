package com.example.furniturestore.domain.usecase.favorites

import com.example.furniturestore.domain.model.Favorite
import com.example.furniturestore.domain.repository.favorites.FavoritesRepository
import javax.inject.Inject

class AddFavoriteUseCase @Inject constructor(
    private val repo: FavoritesRepository
) {
    suspend operator fun invoke(fav: Favorite) = repo.addFavorite(fav)
}

