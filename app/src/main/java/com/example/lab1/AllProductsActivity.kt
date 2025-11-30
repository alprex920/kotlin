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
            // Обработка клика по товару
            println("Клик по товару: ${product.name}")
        }


        binding.recyclerView.apply {
            adapter = this@AllProductsActivity.adapter

            // Для сетки (2 колонны)
            layoutManager = GridLayoutManager(this@AllProductsActivity, 2)

            // Или для вертикального списка
            // layoutManager = LinearLayoutManager(this@MainActivity)
        }


        viewModel.products.observe(this) { products ->
            adapter.updateProducts(products)
        }


        viewModel.error.observe(this) { errorMessage ->
            if (!errorMessage.isNullOrEmpty()) {
                println("Ошибка: $errorMessage")
            }
        }

        // Загружаем товары с сервера
        viewModel.loadProducts()

        setBtnListeners()

//        binding.recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {
//            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
//                super.onScrolled(recyclerView, dx, dy)
//                val layoutManager = recyclerView.layoutManager as LinearLayoutManager
//                val visibleItemCount = layoutManager.childCount
//                val totalItemCount = layoutManager.itemCount
//                val firstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition()
//
//                if (visibleItemCount + firstVisibleItemPosition >= totalItemCount
//                    && firstVisibleItemPosition >= 0) {
//                    // Загружаем еще товары
//                    viewModel.loadMoreProducts()
//                }
//            }
//        })

//        with(binding) {
//            imageButton ..
//                    imageButton2 .. ..
//
//                    imageButton3 ....
//        }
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