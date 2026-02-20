package com.example.furniturestore.presentation.store

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import coil.load
import com.example.furniturestore.databinding.ActivityStoreBinding
import com.example.furniturestore.presentation.cart.CartActivity
import com.example.furniturestore.presentation.detail.ProductDetailActivity
import com.example.furniturestore.presentation.favorites.FavoritesActivity
import com.example.furniturestore.presentation.store.adapter.CategoryAdapter
import com.example.furniturestore.presentation.store.adapter.ProductAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class StoreActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStoreBinding
    private val viewModel: StoreViewModel by viewModels()

    private lateinit var productAdapter: ProductAdapter
    private lateinit var categoryAdapter: CategoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStoreBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupAdapters()
        setupListeners()
        observeState()
    }

    private fun setupAdapters() {
        productAdapter = ProductAdapter(
            onItemClick = { product ->
                openDetails(product.id)
            },
            onFavoriteClick = { product ->
                viewModel.onFavoriteClicked(product)
            }
        )
        binding.popularItemsGrid.adapter = productAdapter

        categoryAdapter = CategoryAdapter {
            viewModel.selectCategory(it.id)
        }
        binding.categoryRecyclerView.adapter = categoryAdapter
    }

    private fun setupListeners() {
        binding.favoriteItems.setOnClickListener {
            startActivity(Intent(this, FavoritesActivity::class.java))
        }

        binding.cartIconImage.setOnClickListener {
            startActivity(
                Intent(this, CartActivity::class.java)
                    .putExtra("whatsappNumber", viewModel.uiState.value.whatsappNumber)
            )
        }

        binding.featuredCard.setOnClickListener {
            viewModel.uiState.value.featured?.let {
                openDetails(it.id)
            }
        }
    }

    private fun observeState() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                categoryAdapter.submitList(state.categories)
                categoryAdapter.setSelected(state.selectedCategory)

                productAdapter.submitList(state.products)
                productAdapter.updateFavorites(state.favoriteIds)

                state.featured?.let {
                    binding.featuredItemName.text = it.name
                    binding.featuredPriceTag.text = "$${it.price}"
                    binding.featuredChairImage.load(it.imageUrl)
                }
            }
        }
    }


    private fun openDetails(productId: String) {
        startActivity(
            Intent(this, ProductDetailActivity::class.java)
                .putExtra("productId", productId)
        )
    }
}
