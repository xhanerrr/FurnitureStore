package com.example.furniturestore.core.firebase

import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirestoreProvider @Inject constructor(
    val db: FirebaseFirestore
)
