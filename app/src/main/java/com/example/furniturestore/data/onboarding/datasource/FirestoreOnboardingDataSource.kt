package com.example.furniturestore.data.onboarding.datasource

import android.util.Log
import com.example.furniturestore.data.onboarding.model.OnboardingDto
import com.example.furniturestore.data.onboarding.model.OnboardingItemDto
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.delay
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirestoreOnboardingDataSource @Inject constructor(
    private val firestore: FirebaseFirestore
) {
    suspend fun getOnboardingItems(): Result<List<OnboardingItemDto>> {
        try {
            val snap = firestore.collection("appData")
                .document("onboarding")
                .get()
                .await()
            //OnboardingResponse


            //Onboarding


            //OnboardingModel


            val dto = snap.toObject(OnboardingDto::class.java)

            return Result.success(dto?.items ?: emptyList())

        } catch (e: Exception) {
           return Result.failure(e)
        }
    }
}