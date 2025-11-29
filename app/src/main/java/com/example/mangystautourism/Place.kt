package com.example.mangystautourism

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Place(
    val name: String,
    val short: String,
    val description: String,
    val lat: Double,
    val lng: Double
) : Parcelable
