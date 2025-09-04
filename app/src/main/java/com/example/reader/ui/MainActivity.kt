package com.example.reader.ui

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.GridLayoutManager
import com.example.reader.R
import com.example.reader.auth.LoginActivity
import com.example.reader.databinding.ActivityMainBinding
import com.example.reader.models.BookCategory
import com.example.reader.ui.adapters.CategoryAdapter
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity(), CategoryAdapter.OnItemClickListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var categoryAdapter: CategoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        // Setup RecyclerView
        setupRecyclerView()

        // Set click listener for profile image
        binding.profileImage.setOnClickListener {
            auth.signOut()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun setupRecyclerView() {
        val categories = listOf(
            BookCategory("CSE Books", R.drawable.ic_computer, "https://library.daffodilvarsity.edu.bd/cse-books"),
            BookCategory("EEE Books", R.drawable.ic_electronics, "https://library.daffodilvarsity.edu.bd/eee-books"),
            BookCategory("Civil Books", R.drawable.ic_engineering, "https://library.daffodilvarsity.edu.bd/civil-books"),
            BookCategory("Mechanical Books", R.drawable.ic_mechanical, "https://library.daffodilvarsity.edu.bd/mechanical-books"),
            BookCategory("Architecture Books", R.drawable.ic_architecture, "https://library.daffodilvarsity.edu.bd/architecture-books"),
            BookCategory("BBA Books", R.drawable.ic_business, "https://library.daffodilvarsity.edu.bd/bba-books")
        )

        categoryAdapter = CategoryAdapter(categories, this)
        binding.categoriesRecyclerView.apply {
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            adapter = categoryAdapter
        }
    }

    override fun onItemClick(category: BookCategory) {
        val intent = Intent(this, WebViewActivity::class.java)
        intent.putExtra("url", category.url)
        intent.putExtra("title", category.name)
        startActivity(intent)
    }
}