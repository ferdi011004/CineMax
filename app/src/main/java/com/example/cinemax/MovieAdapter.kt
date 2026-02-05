package com.example.cinemax

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MovieAdapter(
    private var list: List<Movie>
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    inner class MovieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val poster: ImageView = itemView.findViewById(R.id.imgPoster)
        val title: TextView = itemView.findViewById(R.id.tvTitle)
        val genre: TextView = itemView.findViewById(R.id.tvGenre)
        val rating: TextView = itemView.findViewById(R.id.tvRating)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie, parent, false)
        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: MovieViewHolder,
        position: Int
    ) {
        val movie = list[position]

        holder.title.text = movie.title
        holder.genre.text = movie.genre
        holder.rating.text = "⭐ ${movie.rating}"
        holder.poster.setImageResource(movie.poster)

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailActivity::class.java)

            intent.putExtra("title", movie.title)
            intent.putExtra("genre", movie.genre)
            intent.putExtra("rating", movie.rating)
            intent.putExtra("poster", movie.poster)
            intent.putExtra("synopsis", movie.synopsis)
            intent.putExtra("year", movie.year)
            intent.putExtra("duration", movie.duration)
            intent.putExtra("director", movie.director)
            intent.putExtra("cast", movie.cast)
            intent.putExtra("streaming", movie.streamingUrl)

            context.startActivity(intent)
        }
    }
    override fun getItemCount(): Int = list.size

    // 🔥 INI YANG DICARI updateData
    fun updateData(newList: List<Movie>) {
        list = newList
        notifyDataSetChanged()
    }
}
