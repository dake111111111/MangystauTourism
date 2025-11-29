package com.example.mangystautourism

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mangystautourism.databinding.ActivityMessagesBinding

class MessagesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMessagesBinding
    private lateinit var chatAdapter: ChatAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMessagesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Настройка Toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        // 1. Создаем тестовые данные
        val chatList = createMockChats()

        // 2. Инициализируем адаптер с нашими данными
        chatAdapter = ChatAdapter(chatList)

        // 3. Настраиваем RecyclerView
        binding.rvMessages.apply {
            // Указываем, как элементы будут располагаться (вертикальный список)
            layoutManager = LinearLayoutManager(this@MessagesActivity)
            // Подключаем наш адаптер
            adapter = chatAdapter
        }
    }

    // Функция для создания временного списка чатов для демонстрации
    private fun createMockChats(): List<Chat> {
        return listOf(
            Chat(
                id = "chatbot_01", // Даем уникальный ID для бота
                userName = "Чат-бот Помощник", // Новое имя
                lastMessage = "Я готов ответить на ваши вопросы!", // Приветственное сообщение
                timestamp = "Онлайн", // Статус
                avatarResId = R.drawable.ic_chatbot // Новая иконка
            ),
            Chat(
                id = "2",
                userName = "Отель \"Каспий\"",
                lastMessage = "Ваше бронирование подтверждено.",
                timestamp = "09:30",
                avatarResId = R.drawable.ic_hotel // и эту
            ),
            Chat(
                id = "3",
                userName = "Гид Асхат",
                lastMessage = "Отлично, встречаемся завтра у скалы.",
                timestamp = "Вчера",
                avatarResId = R.drawable.ic_person
            ),
            Chat(
                id = "4",
                userName = "Новости Туризма",
                lastMessage = "Открыт новый маршрут к каньону Бозжыра!",
                timestamp = "25.11",
                avatarResId = R.drawable.ic_news // и эту
            )
        )
    }

    // Обработка нажатия на кнопку "назад"
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}