package com.example.minigrocery.ui.home

import com.example.minigrocery.data.model.Product

interface ProductClickListener {

    fun onAddToCart(product: Product)
    fun onProductClick(product: Product)
}