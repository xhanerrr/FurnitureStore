package com.example.furniturestore.presentation.favorites.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.furniturestore.databinding.ItemFavoriteBinding
import com.example.furniturestore.domain.model.Favorite

class FavoritesAdapter(
    private val onItemClick: (String) -> Unit
) : ListAdapter<Favorite, FavoritesAdapter.ViewHolder>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFavoriteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ViewHolder(
        private val binding: ItemFavoriteBinding,
        private val onItemClick: (String) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Favorite) = with(binding) {
            favoriteImage.load(item.imageUrl)
            favoriteName.text = item.name
            favoritePrice.text = "$${item.price}"
            root.setOnClickListener { onItemClick(item.id) }
        }
    }

    companion object {
        val Diff = object : DiffUtil.ItemCallback<Favorite>() {
            override fun areItemsTheSame(old: Favorite, new: Favorite) = old.id == new.id
            override fun areContentsTheSame(old: Favorite, new: Favorite) = old == new
        }
    }
}
