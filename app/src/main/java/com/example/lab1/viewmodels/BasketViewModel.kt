package com.example.lab1.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab1.dbConnection.RetrofitClient
import com.example.lab1.models.BasketItemWithProduct
import kotlinx.coroutines.launch

class BasketViewModel : ViewModel() {

    private val _basketItems = MutableLiveData<List<BasketItemWithProduct>>()
    val basketItems: LiveData<List<BasketItemWithProduct>> = _basketItems

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadBasketProducts() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = RetrofitClient.apiService.getBasketItemsWithProducts("eq.1")
                _basketItems.value = response
                _error.value = null
            } catch (e: Exception) {
                _error.value = "Ошибка загрузки корзины: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
