package com.example.lab1.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.lab1.databinding.ItemBasketBinding
import android.text.Html
import com.example.lab1.models.BasketItemWithProduct

class BasketAdapter(
    private val basketItems: MutableList<BasketItemWithProduct> = mutableListOf(),
    private val onItemClick: (BasketItemWithProduct) -> Unit = {}
) : RecyclerView.Adapter<BasketAdapter.BasketViewHolder>() {

    inner class BasketViewHolder(
        private val binding: ItemBasketBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(basketItem: BasketItemWithProduct) {
            binding.productImage.load(basketItem.items?.image_url) {
                crossfade(true)
                placeholder(android.R.drawable.ic_menu_gallery)
                error(android.R.drawable.ic_menu_gallery)
            }

            binding.productBrand.text = basketItem.items?.brand
            binding.productName.text = Html.fromHtml("<u> ${basketItem.items?.name}</u>", Html.FROM_HTML_MODE_COMPACT)
            binding.productPrice.text = "₽${basketItem.items?.price}"

            binding.root.setOnClickListener {
                onItemClick(basketItem)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BasketViewHolder {
        val binding = ItemBasketBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BasketViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BasketViewHolder, position: Int) {
        holder.bind(basketItems[position])
    }

    override fun getItemCount(): Int = basketItems.size

    fun updateBasketItems(newItems: List<BasketItemWithProduct>) {
        basketItems.clear()
        basketItems.addAll(newItems)
        notifyDataSetChanged()
    }
}