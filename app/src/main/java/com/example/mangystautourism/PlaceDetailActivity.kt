package com.example.mangystautourism

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mangystautourism.databinding.ActivityPlaceDetailBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class PlaceDetailActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityPlaceDetailBinding
    private lateinit var place: Place
    private lateinit var map: GoogleMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlaceDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        place = intent.getParcelableExtra("place")!!

        binding.tvName.text = place.name
        binding.tvDesc.text = place.description

        binding.btnOpenMap.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:${place.lat},${place.lng}?q=${place.lat},${place.lng}(${Uri.encode(place.name)})")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            startActivity(mapIntent)
        }

        val mapFragment = supportFragmentManager.findFragmentById(R.id.detailMap) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        map = googleMap
        val pos = LatLng(place.lat, place.lng)
        map.addMarker(MarkerOptions().position(pos).title(place.name))
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 12f))
    }
}
