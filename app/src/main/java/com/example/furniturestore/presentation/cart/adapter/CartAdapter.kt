package com.example.furniturestore.presentation.cart.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.furniturestore.databinding.ItemCartProductBinding
import com.example.furniturestore.domain.model.CartProduct

class CartAdapter(
    private val onIncrease: (CartProduct) -> Unit,
    private val onDecrease: (CartProduct) -> Unit,
    private val onDelete: (CartProduct) -> Unit
) : ListAdapter<CartProduct, CartAdapter.CartViewHolder>(DiffCallback()) {

    inner class CartViewHolder(
        private val binding: ItemCartProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CartProduct) = with(binding) {
            cartImage.load(item.imageUrl)
            cartName.text = item.name
            cartPrice.text = "S/ ${item.price * item.quantity}"
            textView.text = item.quantity.toString()
            appCompatTextView4.text = "Stock: ${item.stock}"
            appCompatTextView7.text = item.category

            appCompatButton4.setOnClickListener {
                if (item.quantity < item.stock) onIncrease(item)
            }

            appCompatButton5.setOnClickListener {
                if (item.quantity > 1) onDecrease(item)
            }

            trashCan.setOnClickListener {
                onDelete(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<CartProduct>() {
        override fun areItemsTheSame(oldItem: CartProduct, newItem: CartProduct): Boolean {
            return oldItem.documentId == newItem.documentId
        }

        override fun areContentsTheSame(oldItem: CartProduct, newItem: CartProduct): Boolean {
            return oldItem == newItem
        }
    }
}
