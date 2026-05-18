package com.example.tvandroidapp.data.model

import com.google.gson.annotations.SerializedName

/**
 * Represents the raw TMDB API response for the popular movies endpoint.
 */
data class MovieResponse(
    @SerializedName("results") val results: List<TmdbMovie>,
    @SerializedName("page") val page: Int = 1,
    @SerializedName("total_pages") val totalPages: Int = 1
)

/**
 * Raw TMDB movie object as returned by the API.
 * Mapped to [Movie] domain model in the repository layer.
 */
data class TmdbMovie(
    @SerializedName("id") val id: Long,
    @SerializedName("title") val title: String,
    @SerializedName("overview") val overview: String,
    @SerializedName("poster_path") val posterPath: String?,
    @SerializedName("backdrop_path") val backdropPath: String?,
    @SerializedName("vote_average") val voteAverage: Double = 0.0,
    @SerializedName("release_date") val releaseDate: String = ""
) {
    /**
     * Converts this TMDB API model to the app's Movie domain model.
     */
    fun toMovie(): Movie = Movie(
        id = id,
        title = title,
        studio = if (releaseDate.length >= 4) releaseDate.substring(0, 4) else "Unknown",
        description = overview,
        cardImageUrl = if (posterPath != null)
            "${Movie.IMAGE_BASE_URL}${posterPath}" else "",
        backgroundImageUrl = if (backdropPath != null)
            "${Movie.BACKDROP_BASE_URL}${backdropPath}" else ""
    )
}
