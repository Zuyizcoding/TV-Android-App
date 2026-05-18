package com.example.tvandroidapp.data.model

import java.io.Serializable
import java.net.URI

/**
 * Movie data class representing a movie entity used throughout the app.
 * Implements Serializable to allow passing via Intent extras.
 */
data class Movie(
    val id: Long = 0,
    val title: String = "",
    val studio: String = "",
    val description: String = "",
    val cardImageUrl: String = "",
    val backgroundImageUrl: String = ""
) : Serializable {

    /**
     * Returns the card image as a URI for use with Picasso target.
     */
    fun getCardImageURI(): URI = URI(cardImageUrl)

    companion object {
        const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500"
        const val BACKDROP_BASE_URL = "https://image.tmdb.org/t/p/w1280"
    }
}
