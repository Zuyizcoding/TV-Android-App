package com.example.tvandroidapp.ui.main

import android.graphics.Bitmap
import android.graphics.drawable.BitmapDrawable
import androidx.leanback.widget.ImageCardView
import com.squareup.picasso.Picasso
import com.squareup.picasso.Target

/**
 * Picasso Target implementation that loads a bitmap directly into
 * an ImageCardView's main image slot via setMainImage().
 */
class PicassoImageCardViewTarget(private val cardView: ImageCardView) : Target {

    override fun onBitmapLoaded(bitmap: Bitmap, from: Picasso.LoadedFrom) {
        val bitmapDrawable = BitmapDrawable(cardView.resources, bitmap)
        cardView.mainImage = bitmapDrawable
    }

    override fun onBitmapFailed(e: Exception?, errorDrawable: android.graphics.drawable.Drawable?) {
        cardView.mainImage = errorDrawable
    }

    override fun onPrepareLoad(placeHolderDrawable: android.graphics.drawable.Drawable?) {
        cardView.mainImage = placeHolderDrawable
    }
}
