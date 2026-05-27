package com.example.wishyouwerehere

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

/**
 * Holds data for a single travel location.
 * Implements Parcelable so it can be passed between activities via an Intent.
 */
@Parcelize
data class Location(
    val name: String,
    val city: String,
    val lastVisit: String,
    val rating: Float,
    val imageResId: Int,
    val description: String
) : Parcelable
