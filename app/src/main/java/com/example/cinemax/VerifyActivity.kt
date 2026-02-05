package com.example.cinemax

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class VerifyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify)

        val pref = getSharedPreferences("auth", MODE_PRIVATE)

        findViewById<Button>(R.id.btnContinue).setOnClickListener {
            pref.edit()
                .putBoolean("is_verified", true)
                .apply()

            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
