package com.example.furniturestore.presentation.favorites

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.furniturestore.databinding.ActivityFavoritesBinding
import com.example.furniturestore.core.common.UiState
import com.example.furniturestore.presentation.detail.ProductDetailActivity
import com.example.furniturestore.presentation.favorites.adapter.FavoritesAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FavoritesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoritesBinding
    private val viewModel: FavoritesViewModel by viewModels()
    private lateinit var adapter: FavoritesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFavoritesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = FavoritesAdapter { openDetail(it) }
        binding.favoritesRecyclerView.adapter = adapter

        binding.backButton.setOnClickListener { finish() }

        lifecycleScope.launch {
            viewModel.favoritesState.collect { state ->
                if (state is UiState.Success) {
                    adapter.submitList(state.data)
                }
            }
        }
    }

    private fun openDetail(productId: String) {
        val intent = Intent(this, ProductDetailActivity::class.java)
        intent.putExtra("productId", productId)
        startActivity(intent)
    }
}
