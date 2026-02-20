package com.example.furniturestore.presentation.detail.adapter

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.furniturestore.R
import com.example.furniturestore.databinding.ItemColorVariantBinding
import com.example.furniturestore.domain.model.Variant

class ColorVariantAdapter(
    private var items: List<Variant>,
    private val onClick: (Int) -> Unit
) : RecyclerView.Adapter<ColorVariantAdapter.ViewHolder>() {

    private var selected = 0

    inner class ViewHolder(val binding: ItemColorVariantBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(variant: Variant, isSelected: Boolean) {
            val shape = binding.colorCircle.background as GradientDrawable
            shape.setColor(Color.parseColor(variant.colorHex))

            val strokeColor =
                ContextCompat.getColor(binding.root.context, R.color.color_black)
            val strokeWidth = if (isSelected) 4 else 0
            shape.setStroke(strokeWidth, strokeColor)

            binding.root.setOnClickListener {
                val old = selected
                selected = adapterPosition
                notifyItemChanged(old)
                notifyItemChanged(selected)
                onClick(selected)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(
            ItemColorVariantBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position], position == selected)
    }

    override fun getItemCount() = items.size

    fun update(newItems: List<Variant>) {
        items = newItems
        selected = 0
        notifyDataSetChanged()
    }
}
