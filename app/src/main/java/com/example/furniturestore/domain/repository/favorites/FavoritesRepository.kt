package com.example.furniturestore.domain.repository.favorites

import com.example.furniturestore.domain.model.Favorite
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {

    fun getFavorites(): Flow<List<Favorite>>

    fun isFavorite(id: String): Flow<Boolean>

    suspend fun addFavorite(favorite: Favorite)

    suspend fun removeFavorite(id: String)
}