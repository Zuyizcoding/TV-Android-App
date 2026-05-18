package com.example.tvandroidapp.ui.details

import androidx.leanback.widget.AbstractDetailsDescriptionPresenter
import com.example.tvandroidapp.data.model.Movie

/**
 * Presenter that binds Movie properties to the Leanback details description ViewHolder.
 * Displays title, studio (as subtitle), and description (as body text).
 */
class DetailsDescriptionPresenter : AbstractDetailsDescriptionPresenter() {

    override fun onBindDescription(
        viewHolder: ViewHolder,
        item: Any?
    ) {
        val movie = item as? Movie ?: return

        viewHolder.title.text = movie.title
        viewHolder.subtitle.text = movie.studio
        viewHolder.body.text = movie.description
    }
}
