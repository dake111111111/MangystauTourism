package com.example.mangystautourism

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mangystautourism.databinding.ActivityMapBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityMapBinding
    private lateinit var mMap: GoogleMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMapBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // Шерқала
        val sherkala = LatLng(44.8697, 53.9841)
        mMap.addMarker(MarkerOptions().position(sherkala).title("Шерқала"))

        // Бозжыра
        val bozhyra = LatLng(43.8845, 52.3421)
        mMap.addMarker(MarkerOptions().position(bozhyra).title("Бозжыра"))

        // Отпан тау
        val otpan = LatLng(44.0600, 52.0250)
        mMap.addMarker(MarkerOptions().position(otpan).title("Отпан тау"))

        // Перемещаем камеру на Шерқала
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(sherkala, 8f))
    }
}
