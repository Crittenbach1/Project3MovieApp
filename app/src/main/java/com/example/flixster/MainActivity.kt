package com.example.flixster

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.RequestParams
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import okhttp3.Headers
import org.json.JSONObject


class MainActivity : AppCompatActivity() {

    private val movies = mutableListOf<Movie>()
    private lateinit var adapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recV = findViewById<RecyclerView>(R.id.rvMovies)
        adapter = MovieAdapter(movies)
        recV.adapter = adapter
        recV.layoutManager = LinearLayoutManager(this)

        fetchMovies()
    }

    private fun fetchMovies() {
        val client = AsyncHttpClient()
        val params = RequestParams().apply { put("api_key", Constants.API_KEY) }

        client.get(Constants.NOW_PLAYING_URL, params, object : JsonHttpResponseHandler() {
            override fun onSuccess(statusCode: Int, headers: Headers?, json: JSON) {
                val results = json.jsonObject.getJSONArray("results")
                for (i in 0 until results.length()) {
                    val obj = results.getJSONObject(i)
                    movies.add(
                        Movie(
                            title = obj.getString("title"),
                            overview = obj.getString("overview"),
                            posterPath = obj.getString("poster_path")
                        )
                    )
                }
                adapter.notifyDataSetChanged()
            }

            override fun onFailure(
                statusCode: Int,
                headers: Headers?,
                response: String?,
                throwable: Throwable?
            ) {
                Log.e("MainActivity", "TMDB fetch failed: $statusCode $response", throwable)
            }
        })
    }
}




