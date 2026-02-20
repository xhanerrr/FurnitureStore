package com.example.furniturestore.core.utils

import com.google.firebase.FirebaseException

object ErrorHandler {

    fun handle(e: Exception): String {
        return when (e) {
            is FirebaseException -> "Firebase error"
            else -> "Unknown error"
        }
    }
}
