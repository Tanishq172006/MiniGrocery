package com.example.minigrocery.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.minigrocery.data.model.Product
import com.example.minigrocery.databinding.ItemProductBinding

class ProductAdapter(
    private var products: List<Product>,
    private val listener: ProductClickListener
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(product: Product) {

            binding.tvProductName.text = product.name

            binding.tvPrice.text = "₹${product.price}"

            binding.ivProduct.setImageResource(product.image)

            binding.ivProduct.setOnClickListener {

                listener.onProductClick(product)
            }

            binding.btnAddToCart.setOnClickListener {

                listener.onAddToCart(product)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {

        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {

        holder.bind(products[position])
    }

    override fun getItemCount() = products.size

    fun updateList(newList: List<Product>) {

        products = newList

        notifyDataSetChanged()
    }
}