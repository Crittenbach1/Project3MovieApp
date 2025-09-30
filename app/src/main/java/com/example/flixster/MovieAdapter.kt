package com.example.flixster
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide


class MovieAdapter(
    private val movies: MutableList<Movie>) :
    RecyclerView.Adapter<MovieAdapter.MovieVH>(){



    // ViewHolder class holds references to all UI elements inside the list item layout
    class MovieVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivPoster: ImageView = itemView.findViewById(R.id.movie_image)
        val movieTitle: TextView = itemView.findViewById(R.id.movie_title)
        val movieOverview: TextView = itemView.findViewById(R.id.movie_overview)
    }

    // Inflate the item layout from XML
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie, parent, false)
        return MovieVH(view)
    }

    override fun onBindViewHolder(holder: MovieVH, position: Int) {
        val movie = movies[position]

        // TODO: Step 4b - Bind the park data to the views
        holder.movieTitle.text = movie.title
        holder.movieOverview.text = movie.overview


        // TODO: Step 4c - Use Glide to load the first image

        Glide.with(holder.itemView)
            .load(Constants.IMAGE_BASE_URL + movie.posterPath)
            .into(holder.ivPoster)

    }

    // Tells the RecyclerView how many items to display
    override fun getItemCount(): Int {
        return movies.size
    }
}
