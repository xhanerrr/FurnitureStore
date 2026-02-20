package com.example.furniturestore.presentation.splash

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.furniturestore.databinding.ActivitySplashBinding
import com.example.furniturestore.presentation.onboarding.OnboardingActivity
import com.example.furniturestore.presentation.store.StoreActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val viewModel: SplashViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        observe()
    }

    private fun observe() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    when (state) {
                        is SplashViewState.Progress ->
                            binding.horizontalProgressBar.progress = state.count

                        is SplashViewState.Navigate -> navigate(state.destination)
                    }
                }
            }
        }
    }

    private fun navigate(destination: Destination) {
        val target = when (destination) {
            Destination.STORE -> StoreActivity::class.java
            Destination.ONBOARDING -> OnboardingActivity::class.java
        }
        startActivity(Intent(this, target))
        finish()
    }
}

