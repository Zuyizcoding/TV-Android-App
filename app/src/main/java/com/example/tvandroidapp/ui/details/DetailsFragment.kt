package com.example.tvandroidapp.ui.details

import android.graphics.Bitmap
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.util.Log
import androidx.core.content.ContextCompat
import androidx.leanback.app.DetailsSupportFragment
import androidx.leanback.app.DetailsSupportFragmentBackgroundController
import androidx.leanback.widget.Action
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.ClassPresenterSelector
import androidx.leanback.widget.DetailsOverviewRow
import androidx.leanback.widget.FullWidthDetailsOverviewRowPresenter
import androidx.leanback.widget.FullWidthDetailsOverviewSharedElementHelper
import com.example.tvandroidapp.R
import com.example.tvandroidapp.data.model.Movie
import com.squareup.picasso.Picasso
import com.squareup.picasso.Target

/**
 * DetailsFragment extending DetailsSupportFragment.
 * Receives a Movie via Intent extra and displays its full details
 * using DetailsOverviewRow and DetailsDescriptionPresenter.
 */
class DetailsFragment : DetailsSupportFragment() {

    private lateinit var mSelectedMovie: Movie
    private lateinit var mDetailsBackground: DetailsSupportFragmentBackgroundController
    private lateinit var mPresenterSelector: ClassPresenterSelector
    private lateinit var mAdapter: ArrayObjectAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mDetailsBackground = DetailsSupportFragmentBackgroundController(this)

        // Retrieve Movie from Intent
        @Suppress("DEPRECATION")
        mSelectedMovie = (activity?.intent?.getSerializableExtra(DetailsActivity.MOVIE) as? Movie)
            ?: run {
                Log.e(TAG, "No Movie passed to DetailsFragment")
                requireActivity().finish()
                return
            }

        mPresenterSelector = ClassPresenterSelector()
        mAdapter = ArrayObjectAdapter(mPresenterSelector)

        setupDetailsOverviewRow()
        setupDetailsOverviewRowPresenter()
        adapter = mAdapter
        initializeBackground()
    }

    /**
     * Creates and adds the DetailsOverviewRow with movie poster and action buttons.
     */
    private fun setupDetailsOverviewRow() {
        val row = DetailsOverviewRow(mSelectedMovie)

        // Load movie poster image into the detail row
        if (mSelectedMovie.cardImageUrl.isNotEmpty()) {
            Picasso.get()
                .load(mSelectedMovie.cardImageUrl)
                .resize(DETAIL_THUMB_WIDTH, DETAIL_THUMB_HEIGHT)
                .centerCrop()
                .into(object : Target {
                    override fun onBitmapLoaded(bitmap: Bitmap, from: Picasso.LoadedFrom) {
                        row.setImageBitmap(requireContext(), bitmap)
                    }
                    override fun onBitmapFailed(e: Exception?, errorDrawable: Drawable?) {
                        row.imageDrawable = ContextCompat.getDrawable(
                            requireContext(), android.R.drawable.ic_menu_gallery
                        )
                    }
                    override fun onPrepareLoad(placeHolderDrawable: Drawable?) {
                        row.imageDrawable = placeHolderDrawable
                    }
                })
        }

        // Add Watch action button
        val actionAdapter = ArrayObjectAdapter()
        actionAdapter.add(
            Action(ACTION_WATCH, getString(R.string.action_watch))
        )
        actionAdapter.add(
            Action(ACTION_WISHLIST, getString(R.string.action_wishlist))
        )
        row.actionsAdapter = actionAdapter

        mAdapter.add(row)
    }

    /**
     * Sets up the FullWidthDetailsOverviewRowPresenter and binds it to the DetailsDescriptionPresenter.
     */
    private fun setupDetailsOverviewRowPresenter() {
        val detailsPresenter = FullWidthDetailsOverviewRowPresenter(DetailsDescriptionPresenter())

        // Handle shared element transition from card
        val sharedElementHelper = FullWidthDetailsOverviewSharedElementHelper()
        sharedElementHelper.setSharedElementEnterTransition(
            activity, DetailsActivity.SHARED_ELEMENT_NAME
        )
        detailsPresenter.setListener(sharedElementHelper)
        detailsPresenter.isParticipatingEntranceTransition = false

        detailsPresenter.backgroundColor =
            ContextCompat.getColor(requireContext(), R.color.detail_background)

        mPresenterSelector.addClassPresenter(DetailsOverviewRow::class.java, detailsPresenter)
    }

    /**
     * Load full-size backdrop as parallax background.
     */
    private fun initializeBackground() {
        mDetailsBackground.enableParallax()

        if (mSelectedMovie.backgroundImageUrl.isNotEmpty()) {
            Picasso.get()
                .load(mSelectedMovie.backgroundImageUrl)
                .into(object : Target {
                    override fun onBitmapLoaded(bitmap: Bitmap, from: Picasso.LoadedFrom) {
                        mDetailsBackground.coverBitmap = bitmap
                    }
                    override fun onBitmapFailed(e: Exception?, errorDrawable: Drawable?) {}
                    override fun onPrepareLoad(placeHolderDrawable: Drawable?) {}
                })
        }
    }

    companion object {
        private const val TAG = "DetailsFragment"
        private const val DETAIL_THUMB_WIDTH = 274
        private const val DETAIL_THUMB_HEIGHT = 274
        private const val ACTION_WATCH = 1L
        private const val ACTION_WISHLIST = 2L
    }
}
