package com.example.minigrocery.data.model


data class Order(
    val orderId: String,
    val totalAmount: Double,
    val address: String
)

