package com.example.lab1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.example.lab1.adapters.BasketAdapter
import com.example.lab1.databinding.ActivityBasketBinding
import com.example.lab1.viewmodels.BasketViewModel

class OrdersActivity : AppCompatActivity() {
    private var _viewModel: BasketViewModel? = null
    private var _adapter: BasketAdapter? = null
    private var _binding: ActivityBasketBinding? = null

    private val viewModel
        get() = _viewModel ?: throw IllegalStateException("ViewModel for Basket must not be null")
    private val adapter
        get() = _adapter ?: throw IllegalStateException("Adapter for Basket must not be null")
    private val binding
        get() = _binding ?: throw IllegalStateException("Binding for ActivityBasketBinding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityBasketBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        _viewModel = ViewModelProvider(this).get(BasketViewModel::class.java)
        _adapter = BasketAdapter {

        }
        binding.recyclerView.apply {
            adapter = this@OrdersActivity.adapter
            layoutManager = GridLayoutManager(this@OrdersActivity, 1)
        }

        viewModel.basketItems.observe(this) { basket_items ->
            adapter.updateBasketItems(basket_items)
            val totalPrice = basket_items.sumOf { it.quantity * (it.items?.price?.toDouble() ?: 0.0) }
            binding.summTextView1.text = "₽$totalPrice"
        }
        viewModel.loadBasketProducts()
        viewModel.error.observe(this) { errorMessage ->
            if (!errorMessage.isNullOrEmpty()) {
                println("Ошибка: $errorMessage")
            }
        }

        setBtnListeners()
    }

    fun setBtnListeners()   {
        with(binding) {
            imageButton.setOnClickListener {
                val intent = Intent(this@OrdersActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            imageButton2.setOnClickListener {
                val intent = Intent(this@OrdersActivity, CategoriesActivity::class.java)
                startActivity(intent)
            }
            imageButton3.setOnClickListener {
                val intent = Intent(this@OrdersActivity, BasketActivity::class.java)
                startActivity(intent)
            }
            imageButton4.setOnClickListener {
                val intent = Intent(this@OrdersActivity, ProfileActivity::class.java)
                startActivity(intent)
            }
        }
    }
}