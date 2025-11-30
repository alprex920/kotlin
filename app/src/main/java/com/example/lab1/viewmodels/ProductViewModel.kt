package com.example.lab1.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab1.models.Product
import com.example.lab1.dbConnection.RetrofitClient
import com.example.lab1.models.BasketItem
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadProducts() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = RetrofitClient.apiService.getProducts()
                _products.value = response
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Ошибка загрузки товаров: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
    fun loadProductsByCategory(categoryFilter: String?) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = RetrofitClient.apiService.getProducts()
                if (categoryFilter != null) {
                    _products.value = if (categoryFilter.isNotBlank()) {
                        response.filter { it.category == categoryFilter }
                    } else {
                        response
                    }
                }
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Ошибка загрузки товаров: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadProductByName(name: String) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = RetrofitClient.apiService.getProductByName("eq." + name)
                _products.value = response
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Ошибка загрузки товара: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun addProductToBasket(itemId: Int?, quantity: Int = 1) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val basketItem = BasketItem(basket_id = 1, item_id = itemId, quantity = 1)
                RetrofitClient.apiService.addItemToBasket(basketItem)
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Ошибка добавления в корзину: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}