package com.example.cinemax

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imgPoster = findViewById<ImageView>(R.id.imgPosterDetail)
        val tvTitle = findViewById<TextView>(R.id.tvTitleDetail)
        val tvGenre = findViewById<TextView>(R.id.tvGenreDetail)
        val tvRating = findViewById<TextView>(R.id.tvRatingDetail)
        val tvYear = findViewById<TextView>(R.id.tvYear)
        val tvDuration = findViewById<TextView>(R.id.tvDuration)
        val tvSynopsis = findViewById<TextView>(R.id.tvSynopsis)
        val tvDirector = findViewById<TextView>(R.id.tvDirector)
        val tvCast = findViewById<TextView>(R.id.tvCast)
        val btnStreaming = findViewById<Button>(R.id.btnStreaming)

        // 🔙 BACK BUTTON (BARU)
        val btnBack = findViewById<ImageView>(R.id.btnBack)

        // ===== AMBIL DATA =====
        val poster = intent.getIntExtra("poster", 0)
        val title = intent.getStringExtra("title")
        val genre = intent.getStringExtra("genre")
        val rating = intent.getStringExtra("rating")
        val synopsis = intent.getStringExtra("synopsis")
        val year = intent.getStringExtra("year")
        val duration = intent.getStringExtra("duration")
        val director = intent.getStringExtra("director")
        val cast = intent.getStringExtra("cast")
        val streamingUrl = intent.getStringExtra("streaming")

        // ===== SET UI =====
        imgPoster.setImageResource(poster)
        tvTitle.text = title
        tvGenre.text = genre
        tvRating.text = "⭐ $rating"
        tvYear.text = year
        tvDuration.text = duration
        tvSynopsis.text = synopsis
        tvDirector.text = director
        tvCast.text = cast

        // 🔙 AKSI BACK (BARU)
        btnBack.setOnClickListener {
            finish()
        }

        // ===== STREAMING BUTTON =====
        btnStreaming.setOnClickListener {
            if (!streamingUrl.isNullOrEmpty()) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(streamingUrl))
                startActivity(intent)
            }
        }
    }
}
