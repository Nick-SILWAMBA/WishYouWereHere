package com.example.wishyouwerehere

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.wishyouwerehere.databinding.ActivityDetailBinding

/**
 * Detail screen for a single location.
 * Receives the selected Location as a Parcelable from the Intent and
 * displays all its data, including a RatingBar set on activity creation.
 */
class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_LOCATION = "com.example.wishyouwerehere.EXTRA_LOCATION"
    }

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Retrieve the Location - use the typed API on API 33+, fall back for older devices
        val location: Location? =
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                intent.getParcelableExtra(EXTRA_LOCATION, Location::class.java)
            } else {
                @Suppress("DEPRECATION")
                intent.getParcelableExtra(EXTRA_LOCATION)
            }

        // let ensures we only access location properties if the extra was actually received
        location?.let { loc ->
            supportActionBar?.title = loc.name

            // with(binding) removes the need to write binding. before every view reference
            with(binding) {
                detailImage.setImageResource(loc.imageResId)
                detailImage.contentDescription = loc.name
                detailName.text        = loc.name
                detailCity.text        = loc.city
                detailLastVisit.text   = loc.lastVisit
                detailDescription.text = loc.description
                detailRatingBar.rating = loc.rating
                detailRatingLabel.text = getString(R.string.label_rating_value, loc.rating)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
