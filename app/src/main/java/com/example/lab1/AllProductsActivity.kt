package com.example.lab1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.example.lab1.databinding.ActivityAllProductsBinding
import com.example.lab1.viewmodels.ProductViewModel
import com.example.lab1.adapters.ProductAdapter

class AllProductsActivity : AppCompatActivity() {
    private var _viewModel: ProductViewModel? = null
    private var _adapter: ProductAdapter? = null
    private var _binding: ActivityAllProductsBinding? = null

    private val viewModel
        get() = _viewModel ?: throw IllegalStateException("ViewModel for Products must not be null")
    private val adapter
        get() = _adapter ?: throw IllegalStateException("Adapter for Products must not be null")
    private val binding
        get() = _binding ?: throw IllegalStateException("Binding for ActivityAllProductsBinding must not be null")


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAllProductsBinding.inflate(layoutInflater)

        enableEdgeToEdge()
        setContentView(binding.root)

        _viewModel = ViewModelProvider(this).get(ProductViewModel::class.java)
        _adapter = ProductAdapter { product ->
            val intent = Intent(this@AllProductsActivity, ProductActivity::class.java)
            intent.putExtra("EXTRA_PRODUCT_NAME", product.name)
            startActivity(intent)
        }
        binding.recyclerView.apply {
            adapter = this@AllProductsActivity.adapter
            layoutManager = GridLayoutManager(this@AllProductsActivity, 2)
        }

        viewModel.products.observe(this) { products ->
            adapter.updateProducts(products)
        }
        viewModel.error.observe(this) { errorMessage ->
            if (!errorMessage.isNullOrEmpty()) {
                println("Ошибка: $errorMessage")
            }
        }

        checkCategoryFilter()
        setBtnListeners()
    }

    fun checkCategoryFilter(){
        val category_filter = intent.getStringExtra("EXTRA_KEY_TEXT")

        if(category_filter != null) {
            viewModel.loadProductsByCategory(category_filter)
        } else {
            viewModel.loadProducts()
        }
    }

    fun setBtnListeners() {
        with(binding) {
            imageButton2.setOnClickListener {
                val intent = Intent(this@AllProductsActivity, CategoriesActivity::class.java)
                startActivity(intent)
            }
            imageButton3.setOnClickListener {
                val intent = Intent(this@AllProductsActivity, BasketActivity::class.java)
                startActivity(intent)
            }
            imageButton4.setOnClickListener {
                val intent = Intent(this@AllProductsActivity, ProfileActivity::class.java)
                startActivity(intent)
            }
        }
    }
}