package com.example.minigrocery.data.dummy

import com.example.minigrocery.R
import com.example.minigrocery.data.model.Category
import com.example.minigrocery.data.model.Product

object DummyData {

    val categories = listOf(

        Category("Fruits", R.drawable.ic_launcher_foreground),

        Category("Snacks", R.drawable.ic_launcher_foreground),

        Category("Drinks", R.drawable.ic_launcher_foreground),

        Category("Vegetables", R.drawable.ic_launcher_foreground)
    )

    val products = listOf(

        Product(
            1,
            "Apple",
            120.0,
            R.drawable.apple,
            "Fruits"
        ),

        Product(
            2,
            "Banana",
            60.0,
            R.drawable.bananasmall,
            "Fruits"
        ),

        Product(
            3,
            "Chips",
            20.0,
            R.drawable.chipsreal,
            "Snacks"
        ),

        Product(
            4,
            "Coke",
            40.0,
            R.drawable.pepsi,
            "Drinks"
        )
    )
}

