package com.example.furniturestore.presentation.store.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.furniturestore.databinding.ItemCategorySelectedBinding
import com.example.furniturestore.databinding.ItemCategoryUnselectedBinding
import com.example.furniturestore.domain.model.Category

class CategoryAdapter(
    private val onClick: (Category) -> Unit
) : ListAdapter<Category, RecyclerView.ViewHolder>(DiffCallback) {

    private var selectedCategoryId: String? = null

    fun setSelected(categoryId: String?) {
        selectedCategoryId = categoryId
        notifyDataSetChanged()
    }

    companion object {
        private const val TYPE_UNSELECTED = 0
        private const val TYPE_SELECTED = 1

        val DiffCallback = object : DiffUtil.ItemCallback<Category>() {
            override fun areItemsTheSame(old: Category, new: Category) = old.id == new.id
            override fun areContentsTheSame(old: Category, new: Category) = old == new
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (getItem(position).id == selectedCategoryId) TYPE_SELECTED else TYPE_UNSELECTED
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_SELECTED) {
            SelectedViewHolder(ItemCategorySelectedBinding.inflate(inflater, parent, false))
        } else {
            UnselectedViewHolder(ItemCategoryUnselectedBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        when (holder) {
            is SelectedViewHolder -> holder.bind(item)
            is UnselectedViewHolder -> holder.bind(item)
        }
    }

    inner class UnselectedViewHolder(
        private val binding: ItemCategoryUnselectedBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Category) {
            binding.categoryIconImage.load(item.iconUrl)
            binding.root.setOnClickListener { onClick(item) }
        }
    }

    inner class SelectedViewHolder(
        private val binding: ItemCategorySelectedBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Category) {
            binding.categoryIconImage.load(item.iconUrl)
            binding.categoryNameText.text = item.name
            binding.categoryNameText.visibility = View.VISIBLE
            binding.root.setOnClickListener { onClick(item) }
        }
    }
}
