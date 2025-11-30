package com.example.lab1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import coil.load
import com.example.lab1.adapters.ProductAdapter
import com.example.lab1.databinding.ActivityProductBinding
import com.example.lab1.viewmodels.ProductViewModel

class ProductActivity : AppCompatActivity() {
    private var _viewModel: ProductViewModel? = null
    private var _adapter: ProductAdapter? = null
    private var _binding: ActivityProductBinding? = null
    private var product_id: Int? = 0

    private val viewModel
        get() = _viewModel ?: throw IllegalStateException("ViewModel for Product must not be null")
    private val adapter
        get() = _adapter ?: throw IllegalStateException("Adapter for Product must not be null")
    private val binding
        get() = _binding ?: throw IllegalStateException("Binding for ActivityProductBinding must not be null")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityProductBinding.inflate(layoutInflater)
        _viewModel = ViewModelProvider(this).get(ProductViewModel::class.java)

        enableEdgeToEdge()
        setContentView(binding.root)

        checkProductAvailability()
        setBtnListeners()

        viewModel.products.observe(this) { product ->
            if (product != null) {
                binding.productImage.load(product.first().image_url) {
                    crossfade(true)
                    placeholder(android.R.drawable.ic_menu_gallery)
                    error(android.R.drawable.ic_menu_gallery)
                }
                binding.brandName.text = product.first().brand
                binding.productName.text = product.first().name
                binding.productDescription.text = product.first().description
                binding.productPrice.text = product.first().price.toString()

                product_id = product.first().id
            } else {
                val intent = Intent(this@ProductActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
        }
        viewModel.error.observe(this) { errorMessage ->
            if (!errorMessage.isNullOrEmpty()) {
                println("Ошибка: $errorMessage")
            }
        }
    }

    fun checkProductAvailability() {
        val productName = intent.getStringExtra("EXTRA_PRODUCT_NAME")
        if (!productName.isNullOrEmpty()) {
            viewModel.loadProductByName(productName)
        } else {
            val intent = Intent(this@ProductActivity, AllProductsActivity::class.java)
            startActivity(intent)
        }
    }

    fun setBtnListeners()   {
        with(binding) {
            imageButton.setOnClickListener {
                val intent = Intent(this@ProductActivity, AllProductsActivity::class.java)
                startActivity(intent)
            }
            imageButton2.setOnClickListener {
                val intent = Intent(this@ProductActivity, CategoriesActivity::class.java)
                startActivity(intent)
            }
            imageButton3.setOnClickListener {
                val intent = Intent(this@ProductActivity, BasketActivity::class.java)
                startActivity(intent)
            }
            imageButton4.setOnClickListener {
                val intent = Intent(this@ProductActivity, ProfileActivity::class.java)
                startActivity(intent)
            }
            toBasketButton.setOnClickListener {
                viewModel.addProductToBasket(product_id)
            }
        }
    }
}