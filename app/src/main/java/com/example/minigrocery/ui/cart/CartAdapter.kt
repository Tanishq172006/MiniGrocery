package com.example.minigrocery.ui.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.minigrocery.data.model.CartItem
import com.example.minigrocery.databinding.ItemCartBinding
import com.example.minigrocery.utils.CartManager

class CartAdapter(
    private val items: MutableList<CartItem>,
    private val onCartUpdated: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(
        private val binding: ItemCartBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: CartItem) {

            binding.tvCartItemName.text =
                item.name

            binding.tvCartPrice.text =
                "₹${item.price}"

            binding.tvQuantity.text =
                item.quantity.toString()

            binding.ivCartItem.setImageResource(
                item.image
            )

            binding.btnPlus.setOnClickListener {

                CartManager.increaseQuantity(item)

                notifyDataSetChanged()

                onCartUpdated()
            }

            binding.btnMinus.setOnClickListener {

                CartManager.decreaseQuantity(item)

                notifyDataSetChanged()

                onCartUpdated()
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CartViewHolder {

        val binding =
            ItemCartBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CartViewHolder,
        position: Int
    ) {

        holder.bind(items[position])
    }

    override fun getItemCount() =
        items.size
}