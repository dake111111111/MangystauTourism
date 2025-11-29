package com.example.mangystautourism

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mangystautourism.databinding.ActivityPlacesBinding

class PlacesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPlacesBinding

    private val places = listOf(
        Place("Шерқала","Тұрақты сурет","Шерқала – величественная скала в Маңғыстау",44.8697,53.9841),
        Place("Бозжыра","Тұрақты сурет","Бозжыра – живописный каньон",43.8845,52.3421),
        Place("Отпан тау","Тұрақты сурет","Отпан тау – популярная гора",44.06,52.025)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlacesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerPlaces.layoutManager = LinearLayoutManager(this)
        binding.recyclerPlaces.adapter = PlaceAdapter(places) { place ->
            val i = Intent(this, PlaceDetailActivity::class.java)
            i.putExtra("place", place)
            startActivity(i)
        }
    }
}
