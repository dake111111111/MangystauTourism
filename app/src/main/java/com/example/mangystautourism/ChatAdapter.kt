package com.example.mangystautourism

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.compose.ui.semantics.text
import androidx.recyclerview.widget.RecyclerView
import com.example.mangystautourism.databinding.ItemChatBinding

class ChatAdapter(private val chatList: List<Chat>) : RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {

    inner class ChatViewHolder(val binding: ItemChatBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ItemChatBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ChatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        val currentChat = chatList[position]

        holder.binding.apply {
            ivAvatar.setImageResource(currentChat.avatarResId)
            tvUserName.text = currentChat.userName
            tvLastMessage.text = currentChat.lastMessage
            tvTimestamp.text = currentChat.timestamp
        }

        // *** ВОТ ИЗМЕНЕНИЕ: ДОБАВЛЯЕМ ОБРАБОТЧИК НАЖАТИЙ ***
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            // Создаем Intent для запуска ChatDetailActivity
            val intent = Intent(context, ChatDetailActivity::class.java)

            // Передаем данные в новую активность.
            // Мы можем передать ID чата для загрузки сообщений или просто имя для отображения.
            intent.putExtra("CHAT_ID", currentChat.id)
            intent.putExtra("USER_NAME", currentChat.userName)

            // Запускаем активность
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return chatList.size
    }
}