package com.example.furniturestore.presentation.onboarding

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.furniturestore.databinding.ActivityOnboardingBinding
import com.example.furniturestore.presentation.onboarding.adapter.OnboardingPagerAdapter
import com.example.furniturestore.presentation.onboarding.ui.ErrorRetryDialog
import com.example.furniturestore.presentation.store.StoreActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class OnboardingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardingBinding
    private lateinit var uiController: OnboardingUiController
    private val viewModel: OnboardingViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        uiController = OnboardingUiController(
            context = this,
            viewPager = binding.onboardPager,
            dotsContainer = binding.dotsContainer,
            title = binding.productTitle,
            subtitle = binding.productSubtitle,
            price = binding.productPrice
        )

        observeState()
        observeEvents()
        setupListeners()
    }

    private fun observeState() {
        lifecycleScope.launch {
            viewModel.state.collect { state ->
                when (state) {
                    OnBoardingViewState.Loading -> {
                        showLoading()
                    }

                    is OnBoardingViewState.Content -> {
                        showContent()
                        val adapter = OnboardingPagerAdapter(
                            state.items.map { it.imageUrl }
                        )
                        uiController.bind(adapter, state.items)
                    }

                    is OnBoardingViewState.Error -> {
                        showError(state.message)
                    }
                }
            }
        }
    }

    private fun observeEvents() {
        lifecycleScope.launch {
            viewModel.events.collect { event ->
                when (event) {
                    OnboardingEvent.NavigateToStore -> {
                        startActivity(
                            Intent(
                                this@OnboardingActivity,
                                StoreActivity::class.java
                            )
                        )
                        finish()
                    }
                }
            }
        }
    }

    private fun setupListeners() {
        binding.appCompatButton.setOnClickListener {
            viewModel.onGetStarted()
        }
    }

    private fun showLoading() {
        binding.onboardingContentGroup.visibility = View.GONE
        binding.progressBar.visibility = View.VISIBLE
    }

    private fun showContent() {
        binding.onboardingContentGroup.visibility = View.VISIBLE
        binding.progressBar.visibility = View.GONE
    }

    private fun showError(message: String) {
        binding.onboardingContentGroup.visibility = View.GONE
        binding.progressBar.visibility = View.GONE

        ErrorRetryDialog(
            context = this,
            onRetry = { viewModel.retry() }
        ).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        uiController.clear()
    }
}
