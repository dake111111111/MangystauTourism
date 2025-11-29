package com.example.mangystautourism

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.semantics.text
import com.example.mangystautourism.databinding.ActivityProfileBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.firebase.auth.FirebaseAuth

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding
    private val auth by lazy { FirebaseAuth.getInstance() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Показываем email текущего пользователя
        binding.tvEmail.text = auth.currentUser?.email ?: "Неизвестный пользователь"

        // Настраиваем обработчики кнопок
        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Кнопка выхода
        binding.btnLogout.setOnClickListener {
            auth.signOut()
            navigateToMainScreen()
        }

        // Кнопка удаления аккаунта
        binding.btnDeleteAccount.setOnClickListener {
            showDeleteConfirmationDialog()
        }
    }

    private fun showDeleteConfirmationDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Подтвердите удаление")
            .setMessage("Вы уверены, что хотите навсегда удалить свой аккаунт? Это действие нельзя будет отменить.")
            .setNegativeButton("Отмена") { dialog, _ ->
                dialog.dismiss()
            }
            .setPositiveButton("Удалить") { _, _ ->
                deleteUserAccount()
            }
            .show()
    }

    private fun deleteUserAccount() {
        val user = auth.currentUser
        user?.delete()
            ?.addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "Аккаунт успешно удален", Toast.LENGTH_SHORT).show()
                    navigateToMainScreen()
                } else {
                    // Если удаление требует недавней аутентификации, Firebase вернет ошибку.
                    // Здесь можно реализовать логику повторного входа.
                    Toast.makeText(this, "Ошибка: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    private fun navigateToMainScreen() {
        // Переход на главный экран и очистка стека активностей
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}