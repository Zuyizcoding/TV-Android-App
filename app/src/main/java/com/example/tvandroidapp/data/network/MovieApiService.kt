package com.example.tvandroidapp.data.network

import com.example.tvandroidapp.data.model.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit service interface for the TMDB API v3.
 */
interface MovieApiService {

    /**
     * Fetches a page of popular movies from TMDB.
     * Endpoint: GET /3/movie/popular?api_key=&page=1
     */
    @GET("3/movie/popular")
    suspend fun getPopularMovies(
        @Query("api_key") apiKey: String = API_KEY,
        @Query("page") page: Int = 1
    ): MovieResponse

    companion object {
        const val API_KEY = "fbcdf8671e2e56f998bae1fafcdf3fe3"
        const val BASE_URL = "https://api.themoviedb.org/"
    }
}
