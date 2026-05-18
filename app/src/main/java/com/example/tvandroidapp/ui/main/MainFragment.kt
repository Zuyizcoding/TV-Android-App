package com.example.tvandroidapp.ui.main

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ImageCardView
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.OnItemViewClickedListener
import androidx.leanback.widget.Presenter
import androidx.leanback.widget.Row
import com.example.tvandroidapp.R
import com.example.tvandroidapp.data.model.Movie
import com.example.tvandroidapp.data.network.RetrofitClient
import com.example.tvandroidapp.ui.details.DetailsActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * Main fragment extending BrowseSupportFragment.
 * Fetches popular movies from TMDB and displays them in a Leanback browsable row.
 */
class MainFragment : BrowseSupportFragment() {

    private lateinit var mRowsAdapter: ArrayObjectAdapter

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)

        setupUIElements()
        setupEventListeners()
        loadMovieData()
    }

    /**
     * Configure the BrowseSupportFragment visual elements.
     */
    private fun setupUIElements() {
        title = getString(R.string.browse_title)

        // Load the banner image for the header
        headersState = HEADERS_ENABLED
        isHeadersTransitionOnBackEnabled = true

        // Set header and rows background colors
        brandColor = ContextCompat.getColor(requireContext(), R.color.fastlane_background)
        searchAffordanceColor = ContextCompat.getColor(requireContext(), R.color.search_opaque)
    }

    /**
     * Fetch movies from TMDB API using a coroutine on IO dispatcher,
     * then populate the Leanback rows adapter on the Main thread.
     */
    private fun loadMovieData() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = RetrofitClient.movieApiService.getPopularMovies()
                val movies = response.results.map { it.toMovie() }

                withContext(Dispatchers.Main) {
                    buildRowsAdapter(movies)
                }
            } catch (e: Exception) {
                Log.e(TAG, "Error fetching movies: ${e.message}", e)
            }
        }
    }

    /**
     * Builds the ArrayObjectAdapter from fetched movies and attaches it to the fragment.
     */
    private fun buildRowsAdapter(movies: List<Movie>) {
        mRowsAdapter = ArrayObjectAdapter(ListRowPresenter())

        val cardPresenter = CardPresenter()

        // Row 1 – Popular Movies
        val popularMoviesAdapter = ArrayObjectAdapter(cardPresenter)
        movies.forEach { popularMoviesAdapter.add(it) }
        val popularHeader = HeaderItem(0, getString(R.string.popular_movies))
        mRowsAdapter.add(ListRow(popularHeader, popularMoviesAdapter))

        // Row 2 – Top Rated (same data for now; extend with separate API call if needed)
        val topRatedAdapter = ArrayObjectAdapter(cardPresenter)
        movies.shuffled().take(10).forEach { topRatedAdapter.add(it) }
        val topRatedHeader = HeaderItem(1, getString(R.string.top_rated))
        mRowsAdapter.add(ListRow(topRatedHeader, topRatedAdapter))

        adapter = mRowsAdapter
    }

    /**
     * Sets up item click listener to navigate to DetailsActivity.
     */
    private fun setupEventListeners() {
        setOnSearchClickedListener {
            // Search placeholder – extend as needed
            Log.d(TAG, "Search clicked")
        }

        onItemViewClickedListener = OnItemViewClickedListener {
                itemViewHolder: Presenter.ViewHolder?,
                item: Any?,
                rowViewHolder: androidx.leanback.widget.RowPresenter.ViewHolder?,
                row: Row? ->

            if (item is Movie) {
                Log.d(TAG, "Movie clicked: ${item.title}")

                val intent = Intent(requireContext(), DetailsActivity::class.java).apply {
                    putExtra(DetailsActivity.MOVIE, item)
                }
                val bundle = if (itemViewHolder?.view is ImageCardView) {
                    val imageView = (itemViewHolder.view as ImageCardView).mainImageView
                    androidx.core.app.ActivityOptionsCompat.makeSceneTransitionAnimation(
                        requireActivity(),
                        imageView,
                        DetailsActivity.SHARED_ELEMENT_NAME
                    ).toBundle()
                } else null

                requireActivity().startActivity(intent, bundle)
            }
        }
    }

    companion object {
        private const val TAG = "MainFragment"
    }
}
