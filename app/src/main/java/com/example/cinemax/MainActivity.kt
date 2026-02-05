package com.example.cinemax

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: MovieAdapter
    private lateinit var categoryButtons: List<Button>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ===== RECYCLER =====
        val rvMovie = findViewById<RecyclerView>(R.id.rvMovie)
        rvMovie.layoutManager = GridLayoutManager(this, 2)
        adapter = MovieAdapter(MovieRepository.movies)
        rvMovie.adapter = adapter

        // ===== CATEGORY =====
        val btnAll = findViewById<Button>(R.id.btnAll)
        val btnAksi = findViewById<Button>(R.id.btnAksi)
        val btnDrama = findViewById<Button>(R.id.btnDrama)
        val btnKomedi = findViewById<Button>(R.id.btnKomedi)

        categoryButtons = listOf(btnAll, btnAksi, btnDrama, btnKomedi)

        setActive(btnAll)

        btnAll.setOnClickListener {
            setActive(btnAll)
            adapter.updateData(MovieRepository.movies)
        }

        btnAksi.setOnClickListener {
            setActive(btnAksi)
            adapter.updateData(MovieRepository.movies.filter { it.category == "Aksi" })
        }

        btnDrama.setOnClickListener {
            setActive(btnDrama)
            adapter.updateData(MovieRepository.movies.filter { it.category == "Drama" })
        }

        btnKomedi.setOnClickListener {
            setActive(btnKomedi)
            adapter.updateData(MovieRepository.movies.filter { it.category == "Komedi" })
        }

        setupBottomNav()
    }

    private fun setActive(active: Button) {
        categoryButtons.forEach {
            it.setBackgroundResource(R.drawable.bg_category_inactive)
        }
        active.setBackgroundResource(R.drawable.bg_category_active)
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        // ⚠️ SET SELECTED DULU
        bottomNav.selectedItemId = R.id.menu_home

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> true

                R.id.menu_search -> {
                    startActivity(Intent(this, SearchActivity::class.java))
                    finish()
                    true
                }

                R.id.menu_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    finish()
                    true
                }

                else -> false
            }
        }
    }
}
