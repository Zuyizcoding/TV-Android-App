package com.example.tvandroidapp.ui.main

import android.content.Context
import android.graphics.drawable.BitmapDrawable
import android.view.ViewGroup
import androidx.leanback.widget.ImageCardView
import androidx.leanback.widget.Presenter
import com.example.tvandroidapp.data.model.Movie
import com.squareup.picasso.Picasso
import kotlin.properties.Delegates

/**
 * Presenter for rendering Movie items as ImageCardViews in the Leanback browse row.
 * Card size: 313 x 176 dp.
 */
class CardPresenter : Presenter() {

    private var mDefaultCardImage: BitmapDrawable? = null
    private var sSelectedBackgroundColor: Int by Delegates.notNull()
    private var sDefaultBackgroundColor: Int by Delegates.notNull()

    override fun onCreateViewHolder(parent: ViewGroup): ViewHolder {
        val context = parent.context

        sDefaultBackgroundColor = context.getColor(android.R.color.darker_gray)
        sSelectedBackgroundColor = context.getColor(android.R.color.holo_blue_dark)

        val cardView = object : ImageCardView(context) {
            override fun setSelected(selected: Boolean) {
                updateCardBackgroundColor(this, selected)
                super.setSelected(selected)
            }
        }

        cardView.isFocusable = true
        updateCardBackgroundColor(cardView, false)

        return ViewHolder(cardView)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, item: Any?) {
        val movie = item as? Movie ?: return
        val cardView = viewHolder.view as ImageCardView

        cardView.titleText = movie.title
        cardView.contentText = movie.studio
        cardView.setMainImageDimensions(CARD_WIDTH, CARD_HEIGHT)

        if (movie.cardImageUrl.isNotEmpty()) {
            Picasso.get()
                .load(movie.cardImageUrl)
                .resize(CARD_WIDTH, CARD_HEIGHT)
                .centerCrop()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_gallery)
                .into(PicassoImageCardViewTarget(cardView))
        }
    }

    override fun onUnbindViewHolder(viewHolder: ViewHolder) {
        val cardView = viewHolder.view as ImageCardView
        // Release image references to avoid memory leaks
        cardView.badgeImage = null
        cardView.mainImage = null
        Picasso.get().cancelTag(cardView)
    }

    private fun updateCardBackgroundColor(view: ImageCardView, selected: Boolean) {
        val color = if (selected) sSelectedBackgroundColor else sDefaultBackgroundColor
        view.setBackgroundColor(color)
        view.setInfoAreaBackgroundColor(color)
    }

    companion object {
        private const val CARD_WIDTH = 313
        private const val CARD_HEIGHT = 176
    }
}
