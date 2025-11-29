package com.example.mangystautourism

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.mangystautourism.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Обработчики нажатий на карточки "Карта" и "Места" остаются
        binding.cardMap.setOnClickListener {
            startActivity(Intent(this, MapActivity::class.java))
        }

        binding.cardPlaces.setOnClickListener {
            startActivity(Intent(this, PlacesActivity::class.java))
        }

        // Устанавливаем обработчик для нижней навигационной панели
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Мы уже на главном экране, поэтому ничего не делаем
                    // или можно обновить контент, если это необходимо.
                    true
                }
                R.id.nav_messages -> {
                    // Запускаем активити для сообщений
                    // Убедитесь, что у вас есть MessagesActivity.class
                    startActivity(Intent(this, MessagesActivity::class.java))
                    true
                }
                R.id.nav_profile -> {
                    // Запускаем активити для профиля
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }
}