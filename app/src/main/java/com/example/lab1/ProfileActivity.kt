package com.example.lab1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.lab1.adapters.ProductAdapter
import com.example.lab1.databinding.ActivityProfileBinding
import com.example.lab1.viewmodels.ProductViewModel

class ProfileActivity : AppCompatActivity() {
    private var _viewModel: ProductViewModel? = null
    private var _adapter: ProductAdapter? = null
    private var _binding: ActivityProfileBinding? = null

    private val viewModel
        get() = _viewModel ?: throw IllegalStateException("ViewModel for Profile must not be null")

    private val adapter
        get() = _adapter ?: throw IllegalStateException("Adapter for Profile must not be null")

    private val binding
        get() = _binding ?: throw IllegalStateException("Binding for ActivityProfileBinding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityProfileBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)


        _viewModel = ViewModelProvider(this).get(ProductViewModel::class.java)


        setBtnListeners()
    }

    fun setBtnListeners()   {
        with(binding) {
            imageButton.setOnClickListener {
                val intent = Intent(this@ProfileActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            imageButton2.setOnClickListener {
                val intent = Intent(this@ProfileActivity, CategoriesActivity::class.java)
                startActivity(intent)
            }
            imageButton3.setOnClickListener {
                val intent = Intent(this@ProfileActivity, BasketActivity::class.java)
                startActivity(intent)
            }
            imageButton4.setOnClickListener {
                val intent = Intent(this@ProfileActivity, ProfileActivity::class.java)
                startActivity(intent)
            }
            ordersButton.setOnClickListener {
                val intent = Intent(this@ProfileActivity, OrdersActivity::class.java)
                startActivity(intent)
            }
        }
    }

}