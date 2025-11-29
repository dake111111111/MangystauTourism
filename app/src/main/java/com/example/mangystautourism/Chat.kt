package com.example.mangystautourism

data class Chat(
    val id: String,
    val userName: String,
    val lastMessage: String,
    val timestamp: String,
    val avatarResId: Int // Используем ID ресурса для аватара (например, R.drawable.ic_person)
)