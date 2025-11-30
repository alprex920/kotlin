package com.example.lab1.models

data class BasketItem(
    val basket_id: Int = 1,
    val item_id: Int?,
    val quantity: Int
)

data class BasketItemWithProduct(
    val item_id: Int,
    val quantity: Int,
    val items: Product?
)