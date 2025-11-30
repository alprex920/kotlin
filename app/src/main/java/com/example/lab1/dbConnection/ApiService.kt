package com.example.lab1.dbConnection

import com.example.lab1.models.BasketItem
import com.example.lab1.models.BasketItemWithProduct
import com.example.lab1.models.Product
import retrofit2.http.GET
import retrofit2.http.Body
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    @GET("items")
    suspend fun getProducts(): List<Product>

    @GET("items")
    suspend fun getProductByName(@Query("name") name: String): List<Product>

    @POST("basket_items")
    suspend fun addItemToBasket(@Body basketItem: BasketItem): BasketItem

    @GET("basket_items")
    suspend fun getBasketItemsWithProducts(
        @Query("basket_id") eq: String = "1",
        @Query("select") select: String = "item_id,quantity,items:basket_items_item_id_fkey(*)"
    ): List<BasketItemWithProduct>
}