package com.example.minigrocery.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.minigrocery.data.model.CartItem

@Dao
interface CartDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: CartItem)

    @Delete
    suspend fun deleteItem(item: CartItem)

    @Query("SELECT * FROM cart_items")
    fun getCartItems(): LiveData<List<CartItem>>

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()
}