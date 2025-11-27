package com.example.borisov_zd2_v1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import androidx.appcompat.widget.AppCompatImageButton

class main_screen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_screen)

        val discussionButton1 = findViewById<AppCompatImageButton>(R.id.discussionButton1)
        val discussionButton2 = findViewById<AppCompatImageButton>(R.id.discussionButton2)
        val favoritesButton = findViewById<AppCompatImageButton>(R.id.favoritesButton)

        discussionButton1.setOnClickListener {
            val intent = Intent(this, chat_list_screen::class.java)
            startActivity(intent)
        }

        discussionButton2.setOnClickListener {
            val intent = Intent(this, chat_list_screen::class.java)
            startActivity(intent)
        }

        favoritesButton.setOnClickListener {
            val intent = Intent(this, movies_screen::class.java)
            startActivity(intent)
        }
    }
}