package com.example.furniturestore.presentation.cart

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.furniturestore.databinding.ActivityCartBinding
import com.example.furniturestore.presentation.cart.adapter.CartAdapter
import kotlinx.coroutines.launch
import androidx.core.net.toUri

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private val viewModel: CartViewModel by viewModels()
    private lateinit var cartAdapter: CartAdapter

    private val userId = "userId"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        cartAdapter = CartAdapter(
            onIncrease = { viewModel.increaseQuantity(userId, it) },
            onDecrease = { viewModel.decreaseQuantity(userId, it) },
            onDelete = { viewModel.deleteItem(userId, it) }
        )

        binding.cartRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.cartRecyclerView.adapter = cartAdapter

        viewModel.loadCartProducts(userId)

        lifecycleScope.launch {
            viewModel.cartProducts.collect {
                cartAdapter.submitList(it)
            }
        }

        lifecycleScope.launch {
            viewModel.totalPrice.collect {
                binding.orderSummary.text = "Total: S/ $it"
            }
        }

        lifecycleScope.launch {
            viewModel.isBuyNowEnabled.collect {
                binding.btnBuyNow.isEnabled = it
            }
        }

        val whatsappNumber = intent.getStringExtra("whatsappNumber") ?: ""

        binding.btnBuyNow.setOnClickListener {
            val message = viewModel.buildOrderMessage()

            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, message)
                putExtra("jid", "$whatsappNumber@s.whatsapp.net")
                setPackage("com.whatsapp")
            }

            try {
                startActivity(intent)
            } catch (e: Exception) {
                val fallback = Intent(
                    Intent.ACTION_VIEW,
                    "https://wa.me/$whatsappNumber?text=${Uri.encode(message)}".toUri()
                )
                startActivity(fallback)
            }
        }

        binding.backButton.setOnClickListener { finish() }
    }
}
