package com.example.cinemax

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        setupBottomNav()
        loadProfile()

        findViewById<TextView>(R.id.btnEditProfile).setOnClickListener {
            startActivity(Intent(this, EditProfileActivity::class.java))
        }

        findViewById<TextView>(R.id.btnAbout).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadProfile()
    }

    private fun loadProfile() {
        val pref = getSharedPreferences("user_pref", MODE_PRIVATE)
        findViewById<TextView>(R.id.tvName).text =
            pref.getString("name", "Ferdiansah")
        findViewById<TextView>(R.id.tvEmail).text =
            pref.getString("email", "ferdi@email.com")
        findViewById<TextView>(R.id.tvWatchedCount).text = "12"
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        // ⚠️ SET SELECTED DULU (INI KUNCI!)
        bottomNav.selectedItemId = R.id.menu_profile

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                    true
                }

                R.id.menu_search -> {
                    startActivity(Intent(this, SearchActivity::class.java))
                    finish()
                    true
                }

                R.id.menu_profile -> true

                else -> false
            }
        }
    }
}
