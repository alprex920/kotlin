package com.example.lab1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.lab1.adapters.ProductAdapter
import com.example.lab1.databinding.ActivityBasketBinding
import com.example.lab1.databinding.ActivityProductBinding
import com.example.lab1.viewmodels.ProductViewModel

class BasketActivity : AppCompatActivity() {

    private var _viewModel: ProductViewModel? = null
    private var _adapter: ProductAdapter? = null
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

        _viewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        setBtnListeners()
    }

    fun setBtnListeners()   {
        with(binding) {
            imageButton.setOnClickListener {
                val intent = Intent(this@BasketActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            imageButton2.setOnClickListener {
                val intent = Intent(this@BasketActivity, CategoriesActivity::class.java)
                startActivity(intent)
            }
            imageButton4.setOnClickListener {
                val intent = Intent(this@BasketActivity, ProfileActivity::class.java)
                startActivity(intent)
            }
        }
    }
}