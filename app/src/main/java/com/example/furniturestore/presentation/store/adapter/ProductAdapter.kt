package com.example.furniturestore.presentation.store.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.furniturestore.R
import com.example.furniturestore.databinding.ItemProductGridBinding
import com.example.furniturestore.domain.model.Product

class ProductAdapter(
    private val onItemClick: (Product) -> Unit,
    private val onFavoriteClick: (Product) -> Unit
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(DiffCallback) {

    private var favoriteIds: Set<String> = emptySet()

    fun updateFavorites(ids: Set<String>) {
        favoriteIds = ids
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductGridBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ProductViewHolder(
        private val binding: ItemProductGridBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) = with(binding) {
            productImage.load(product.imageUrl)

            val icon = if (favoriteIds.contains(product.id)) {
                R.drawable.ic_heart_filled
            } else {
                R.drawable.ic_heart
            }

            favoriteIcon.setImageResource(icon)

            root.setOnClickListener { onItemClick(product) }
            favoriteIcon.setOnClickListener { onFavoriteClick(product) }
        }
    }

    companion object {
        val DiffCallback = object : DiffUtil.ItemCallback<Product>() {
            override fun areItemsTheSame(old: Product, new: Product) = old.id == new.id
            override fun areContentsTheSame(old: Product, new: Product) = old == new
        }
    }
}
