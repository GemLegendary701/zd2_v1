package com.example.borisov_zd2_v1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class sign_in_screen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.sign_in_screen_activity)

        val signInButton = findViewById<Button>(R.id.signInButton)
        val emailEditText = findViewById<EditText>(R.id.emailEditText)
        val passwordEditText = findViewById<EditText>(R.id.passwordEditText)

        signInButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            // Проверка на пустой email
            if (email.isEmpty()) {
                Toast.makeText(this, "Введите email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Проверка формата email
            if (!email.contains("@")) {
                Toast.makeText(this, "Email должен содержать @", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Проверка на пустой пароль
            if (password.isEmpty()) {
                Toast.makeText(this, "Введите пароль", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Проверка длины пароля
            if (password.length < 4) {
                Toast.makeText(this, "Пароль должен быть не менее 4 символов", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, main_screen::class.java)
            startActivity(intent)
        }
    }
}