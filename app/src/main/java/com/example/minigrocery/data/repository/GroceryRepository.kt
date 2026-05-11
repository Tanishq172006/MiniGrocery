package com.example.minigrocery.data.repository

import androidx.lifecycle.LiveData
import com.example.minigrocery.data.local.CartDao
import com.example.minigrocery.data.model.CartItem

class GroceryRepository(
    private val cartDao: CartDao
) {

    val cartItems: LiveData<List<CartItem>> =
        cartDao.getCartItems()

    suspend fun insertItem(item: CartItem) {

        cartDao.insertItem(item)
    }

    suspend fun deleteItem(item: CartItem) {

        cartDao.deleteItem(item)
    }

    suspend fun clearCart() {

        cartDao.clearCart()
    }
}