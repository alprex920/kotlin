package com.example.lab1.dbConnection

import com.example.lab1.models.Product
import retrofit2.http.GET
import com.example.lab1.models.ProductsResponse

interface ApiService {
    @GET("items")
    suspend fun getProducts(): List<Product>
}