package com.example.mangystautourism

data class ChatMessage(
    val text: String,
    val type: MessageType
)

enum class MessageType {
    SENT,
    RECEIVED
}