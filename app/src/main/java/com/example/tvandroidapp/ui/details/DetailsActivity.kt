package com.example.tvandroidapp.ui.details

import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import com.example.tvandroidapp.R

/**
 * DetailsActivity hosts the DetailsFragment.
 * Receives Movie data via Intent extra key [MOVIE].
 */
class DetailsActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)
    }

    companion object {
        /** Intent extra key for passing a [com.example.tvandroidapp.data.model.Movie] object. */
        const val MOVIE = "Movie"
        /** Shared element name for card-to-detail transition animation. */
        const val SHARED_ELEMENT_NAME = "hero_image"
    }
}
