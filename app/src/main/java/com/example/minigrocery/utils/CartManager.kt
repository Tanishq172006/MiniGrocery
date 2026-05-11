package com.example.minigrocery.utils

import com.example.minigrocery.data.model.CartItem

object CartManager {

    val cartItems = mutableListOf<CartItem>()

    fun addItem(item: CartItem) {

        val existingItem =
            cartItems.find {
                it.productId == item.productId
            }

        if (existingItem != null) {

            val index = cartItems.indexOf(existingItem)

            cartItems[index] =
                existingItem.copy(
                    quantity = existingItem.quantity + 1
                )

        } else {

            cartItems.add(item)
        }
    }

    fun increaseQuantity(item: CartItem) {

        val index = cartItems.indexOf(item)

        cartItems[index] =
            item.copy(
                quantity = item.quantity + 1
            )
    }

    fun decreaseQuantity(item: CartItem) {

        val index = cartItems.indexOf(item)

        if (item.quantity > 1) {

            cartItems[index] =
                item.copy(
                    quantity = item.quantity - 1
                )

        } else {

            cartItems.remove(item)
        }
    }

    fun getTotalPrice(): Double {

        return cartItems.sumOf {
            it.price * it.quantity
        }
    }
}