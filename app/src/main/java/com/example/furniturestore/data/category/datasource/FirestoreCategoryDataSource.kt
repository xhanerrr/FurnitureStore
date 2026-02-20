package com.example.furniturestore.data.category.datasource

import com.example.furniturestore.data.category.mapper.toDomain
import com.example.furniturestore.data.category.model.CategoryDto
import com.example.furniturestore.domain.model.Category
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirestoreCategoryDataSource @Inject constructor(
    private val firestore: FirebaseFirestore
) {

    fun observeCategories(): Flow<List<Category>> = callbackFlow {
        val listener = firestore.collection("categories")
            .orderBy("order")
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val categories = snapshot.documents.mapNotNull { doc ->
                        doc.toObject(CategoryDto::class.java)?.toDomain(doc.id)
                    }
                    trySend(categories)
                }
            }

        awaitClose { listener.remove() }
    }
}
