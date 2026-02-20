package com.example.furniturestore.data.favorites

import com.example.furniturestore.domain.model.Favorite
import com.example.furniturestore.domain.repository.favorites.FavoritesRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FavoritesRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : FavoritesRepository {

    private val favoritesRef get() =
        firestore.collection("userData")
            .document("staticUser")
            .collection("favorites")

    override fun getFavorites(): Flow<List<Favorite>> = callbackFlow {
        val listener = favoritesRef.addSnapshotListener { snap, _ ->
            if (snap != null) {
                val list = snap.documents.mapNotNull { it.toObject(Favorite::class.java) }
                trySend(list)
            }
        }
        awaitClose { listener.remove() }
    }

    override fun isFavorite(id: String): Flow<Boolean> = callbackFlow {
        val listener = favoritesRef.document(id)
            .addSnapshotListener { doc, _ ->
                trySend(doc != null && doc.exists())
            }
        awaitClose { listener.remove() }
    }

    override suspend fun addFavorite(favorite: Favorite) {
        favoritesRef.document(favorite.id).set(favorite)
    }

    override suspend fun removeFavorite(id: String) {
        favoritesRef.document(id).delete()
    }
}
