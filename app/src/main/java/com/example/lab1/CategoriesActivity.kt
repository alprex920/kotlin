package com.example.lab1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.lab1.adapters.ProductAdapter
import com.example.lab1.databinding.ActivityCategoriesBinding
import com.example.lab1.viewmodels.ProductViewModel

class CategoriesActivity : AppCompatActivity() {
    private var _viewModel: ProductViewModel? = null
    private var _adapter: ProductAdapter? = null
    private var _binding: ActivityCategoriesBinding? = null

    private val viewModel
        get() = _viewModel ?: throw IllegalStateException("ViewModel for Categories must not be null")

    private val adapter
        get() = _adapter ?: throw IllegalStateException("Adapter for Categories must not be null")

    private val binding
        get() = _binding ?: throw IllegalStateException("Binding for ActivityCategoriesBinding must not be null")


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityCategoriesBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        _viewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        setBtnListeners()
    }


    fun setBtnListeners()   {
        with(binding) {
            imageButton.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            imageButton3.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, BasketActivity::class.java)
                startActivity(intent)
            }
            imageButton4.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, ProfileActivity::class.java)
                startActivity(intent)
            }
            categoryButton.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            categoryButton2.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            categoryButton3.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            categoryButton4.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            categoryButton5.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            categoryButton6.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            categoryButton7.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            categoryButton8.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            categoryButton9.setOnClickListener {
                val intent = Intent(this@CategoriesActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
        }
    }
}