package com.example.wishyouwerehere

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.wishyouwerehere.databinding.ActivityMainBinding

/**
 * Main screen - shows four location cards in a 2x2 grid.
 * Tapping a card launches DetailActivity with that location's data.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val locations = LocationRepository.getSampleLocations()

        // Pair each card view with its matching location using zip(),
        // then bind the data and attach a click listener to each.
        val cardViews = listOf(binding.card0, binding.card1, binding.card2, binding.card3)

        cardViews.zip(locations).forEach { (card, location) ->
            card.bind(location)

            card.setOnClickListener {
                startActivity(
                    Intent(this, DetailActivity::class.java).apply {
                        putExtra(DetailActivity.EXTRA_LOCATION, location)
                    }
                )
            }
        }
    }
}
