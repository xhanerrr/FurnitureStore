package com.example.furniturestore.data.product.datasource

import com.example.furniturestore.data.product.mapper.toDomain
import com.example.furniturestore.data.product.model.ProductDto
import com.example.furniturestore.domain.model.Product
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirestoreProductDataSource @Inject constructor(
    private val firestore: FirebaseFirestore
) {

    fun observeProducts(): Flow<List<Product>> = callbackFlow {
        val listener = firestore.collection("products")
            .addSnapshotListener { snapshot, _ ->

                if (snapshot != null) {
                    val products = snapshot.documents.map { doc ->
                        val dto = doc.toObject(ProductDto::class.java)
                        dto?.toDomain(doc.id) ?: Product()
                    }
                    trySend(products)
                }
            }

        awaitClose { listener.remove() }
    }

    suspend fun getProductDetail(id: String): Product {
        val snapshot = firestore.collection("products")
            .document(id)
            .get()
            .await()

        val dto = snapshot.toObject(ProductDto::class.java)
        return dto?.toDomain(snapshot.id) ?: Product()
    }
}
