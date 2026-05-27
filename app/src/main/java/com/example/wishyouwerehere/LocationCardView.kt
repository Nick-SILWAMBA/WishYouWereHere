package com.example.wishyouwerehere

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.cardview.widget.CardView

/**
 * Custom compound view for a location card (image + name + city + rating).
 * Used four times in the main grid - keeps the layout and binding logic in one place.
 */
class LocationCardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : CardView(context, attrs, defStyleAttr) {

    private val imageView:    ImageView
    private val nameTextView: TextView
    private val cityTextView: TextView
    private val ratingBar:    RatingBar

    init {
        LayoutInflater.from(context).inflate(R.layout.item_location_card, this, true)
        imageView    = findViewById(R.id.cardImage)
        nameTextView = findViewById(R.id.cardName)
        cityTextView = findViewById(R.id.cardCity)
        ratingBar    = findViewById(R.id.cardRatingBar)
    }

    /**
     * Populates the card with data from a Location object.
     */
    fun bind(location: Location) {
        with(location) {
            imageView.setImageResource(imageResId)
            imageView.contentDescription = name
            nameTextView.text            = name
            cityTextView.text            = city
            ratingBar.rating             = rating
        }
    }
}
