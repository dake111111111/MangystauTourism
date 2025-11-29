package com.example.mangystautourism

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.size
import androidx.compose.ui.semantics.text
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mangystautourism.databinding.ActivityChatDetailBinding
import com.github.kittinunf.fuel.Fuel
import com.github.kittinunf.fuel.coroutines.awaitString
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put

class ChatDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatDetailBinding
    private val messageList = mutableListOf<ChatMessage>()
    private lateinit var messageAdapter: MessageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()

        val chatId = intent.getStringExtra("CHAT_ID")
        val userName = intent.getStringExtra("USER_NAME")

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = userName ?: "Чат"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }

        if (chatId == "chatbot_01") {
            setupChatbotLogic()
            addMessageToList(ChatMessage("Здравствуйте! Я ваш виртуальный помощник на базе Cohere. Чем могу помочь?", MessageType.RECEIVED))
        } else {
            setupHumanChatLogic()
        }
    }

    private fun setupRecyclerView() {
        messageAdapter = MessageAdapter(messageList)
        binding.rvChatMessages.apply {
            adapter = messageAdapter
            layoutManager = LinearLayoutManager(this@ChatDetailActivity)
        }
    }

    private fun addMessageToList(message: ChatMessage) {
        messageList.add(message)
        messageAdapter.notifyItemInserted(messageList.size - 1)
        binding.rvChatMessages.scrollToPosition(messageList.size - 1)
    }

    private fun setupChatbotLogic() {
        binding.btnSend.setOnClickListener {
            val userMessageText = binding.etMessage.text.toString()
            if (userMessageText.isNotBlank()) {
                addMessageToList(ChatMessage(userMessageText, MessageType.SENT))
                binding.etMessage.text.clear()

                val loadingMessage = ChatMessage("...", MessageType.RECEIVED)
                addMessageToList(loadingMessage)

                lifecycleScope.launch {
                    val botResponseText = getBotResponse(userMessageText)
                    val loadingMessageIndex = messageList.indexOf(loadingMessage)
                    if (loadingMessageIndex != -1) {
                        val botResponseMessage = ChatMessage(botResponseText, MessageType.RECEIVED)
                        messageList[loadingMessageIndex] = botResponseMessage
                        messageAdapter.notifyItemChanged(loadingMessageIndex)
                    }
                }
            }
        }
    }

    // --- НОВАЯ ВЕРСИЯ ФУНКЦИИ ДЛЯ COHERE API ---
    private suspend fun getBotResponse(query: String): String {
        // URL для API Cohere
        val url = "https://api.cohere.ai/v1/chat"

        // Формируем тело JSON-запроса для Cohere
        val requestBody = buildJsonObject {
            put("message", query)
            // Можно добавить и другие параметры, но для начала хватит этого
        }.toString()

        return try {
            // Выполняем POST-запрос с помощью Fuel
            val httpResult = Fuel.post(url)
                .header("Authorization", "Bearer ${BuildConfig.COHERE_API_KEY}") // Cohere использует заголовок Authorization
                .header("Content-Type", "application/json")
                .body(requestBody)
                .awaitString()

            // Разбираем JSON-ответ от Cohere
            val json = Json { ignoreUnknownKeys = true }
            val jsonResponse = json.parseToJsonElement(httpResult).jsonObject
            val text = jsonResponse["text"]?.jsonPrimitive?.content

            text ?: "Не удалось разобрать ответ от Cohere."

        } catch (e: Exception) {
            Log.e("CohereError_Fuel", "Ошибка при запросе к Cohere API: ${e.localizedMessage}", e)
            val errorBody = e.cause?.message
            if (errorBody != null) {
                // Попробуем извлечь сообщение об ошибке из ответа Cohere
                try {
                    val json = Json { ignoreUnknownKeys = true }
                    val errorJson = json.parseToJsonElement(errorBody).jsonObject
                    val errorMessage = errorJson["message"]?.jsonPrimitive?.content
                    return "Ошибка API Cohere: $errorMessage"
                } catch (_: Exception) {
                    // Если не удалось распарсить, возвращаем как есть
                    return "Ошибка API Cohere: $errorBody"
                }
            }
            "Ошибка сети: ${e.localizedMessage}"
        }
    }

    private fun setupHumanChatLogic() {
        // Этот код для чата между людьми, оставляем без изменений
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}