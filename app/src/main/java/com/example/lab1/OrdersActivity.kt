package com.example.lab1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.lab1.adapters.ProductAdapter
import com.example.lab1.databinding.ActivityOrdersBinding
import com.example.lab1.viewmodels.ProductViewModel

class OrdersActivity : AppCompatActivity() {

    private var _viewModel: ProductViewModel? = null
    private var _adapter: ProductAdapter? = null
    private var _binding: ActivityOrdersBinding? = null

    private val viewModel
        get() = _viewModel ?: throw IllegalStateException("ViewModel for Orders must not be null")

    private val adapter
        get() = _adapter ?: throw IllegalStateException("Adapter for Orders must not be null")

    private val binding
        get() = _binding ?: throw IllegalStateException("Binding for ActivityOrdersBinding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityOrdersBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        _viewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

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