package com.example.furniturestore.core.firebase

import com.google.firebase.storage.FirebaseStorage
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirebaseStorageProvider @Inject constructor(
    val storage: FirebaseStorage
)
