package com.example.furniturestore.presentation.detail

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.furniturestore.databinding.ActivityProductDetailBinding
import com.example.furniturestore.domain.model.Product
import com.example.furniturestore.presentation.cart.CartActivity
import com.example.furniturestore.core.common.UiState
import com.example.furniturestore.presentation.detail.adapter.ColorVariantAdapter
import com.example.furniturestore.presentation.detail.adapter.ImageSliderAdapter
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ProductDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductDetailBinding
    private val viewModel: ProductDetailViewModel by viewModels()

    private lateinit var imageAdapter: ImageSliderAdapter
    private lateinit var colorAdapter: ColorVariantAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val productId = intent.getStringExtra("productId") ?: return
        val userId = "userId"

        binding.appCompatImageButton.setOnClickListener { finish() }

        binding.appCompatImageButton2.setOnClickListener {
            viewModel.toggleFavorite()
        }

        binding.itemCartBtn.setOnClickListener {
            viewModel.addToCart(userId)

            binding.itemCartBtn.animate()
                .scaleX(0.85f)
                .scaleY(0.85f)
                .setDuration(120)
                .withEndAction {
                    binding.itemCartBtn.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(120)
                        .start()
                }
                .start()

            Toast.makeText(this, "Añadido al carrito", Toast.LENGTH_SHORT).show()
        }

        binding.appCompatButton3.setOnClickListener {
            viewModel.addToCart(userId)
            startActivity(Intent(this, CartActivity::class.java))
        }

        val flexboxLayoutManager = FlexboxLayoutManager(this)
        flexboxLayoutManager.flexDirection = FlexDirection.ROW
        flexboxLayoutManager.justifyContent = JustifyContent.CENTER
        binding.colorRecycler.layoutManager = flexboxLayoutManager

        setupObservers()
        viewModel.loadProduct(productId)
    }

    private fun setupObservers() {
        lifecycleScope.launch {
            combine(
                viewModel.uiState,
                viewModel.selectedVariant,
                viewModel.isFavorite
            ) { state, variantIndex, fav ->
                Triple(state, variantIndex, fav)
            }.collect { (state, index, isFavorite) ->
                if (state is UiState.Success) {
                    bindProduct(state.data, index, isFavorite)
                }
            }
        }
    }

    private fun bindProduct(
        product: Product,
        selectedIndex: Int,
        isFavorite: Boolean
    ) = with(binding) {

        appCompatTextView2.text = product.name
        productDescription.text = product.description

        val variants = product.variants

        if (variants.isNullOrEmpty()) {
            colorContainer.visibility = View.GONE
        } else {
            colorContainer.visibility = View.VISIBLE

            if (!::colorAdapter.isInitialized) {
                colorAdapter = ColorVariantAdapter(variants) {
                    viewModel.selectVariant(it)
                }
                colorRecycler.adapter = colorAdapter
            } else {
                colorAdapter.update(variants)
            }
        }

        val finalImages =
            variants.getOrNull(selectedIndex)?.images ?: product.images

        val finalPrice =
            variants.getOrNull(selectedIndex)?.price ?: product.price

        productPrice.text = "$$finalPrice"

        if (!::imageAdapter.isInitialized) {
            imageAdapter = ImageSliderAdapter(finalImages)
            imagePager.adapter = imageAdapter
        } else {
            imageAdapter.update(finalImages)
        }

        val icon =
            if (isFavorite)
                com.example.furniturestore.R.drawable.ic_heart_filled
            else
                com.example.furniturestore.R.drawable.ic_heart

        appCompatImageButton2.setImageResource(icon)
    }
}
