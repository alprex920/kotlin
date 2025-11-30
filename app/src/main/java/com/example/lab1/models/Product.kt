package com.example.lab1.models

import com.google.gson.annotations.SerializedName

data class Product(
    val id: Int,
    val name: String,
    val brand: String,
    val category: String,
    val description: String,
    @SerializedName("image_url")
    val image_url: String,
    val price: Double
)

data class ProductsResponse(
    val items: List<Product>
)