package com.example.lr3s

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val button5 = findViewById<Button>(R.id.button5)
        button5.setOnClickListener {
            button5.setBackgroundColor(Color.RED)
            val textview5 = findViewById<TextView>(R.id.textView5)
            textview5.text = "Неправильно!"
        }

        val button4 = findViewById<Button>(R.id.button4)
        button4.setOnClickListener {
            button4.setBackgroundColor(Color.RED)
            val textview5 = findViewById<TextView>(R.id.textView5)
            textview5.text = "Неправильно!"
        }

        val button3 = findViewById<Button>(R.id.button3)
        button3.setOnClickListener {
            var intent = Intent(this, MainActivity3::class.java)
            startActivity(intent)
        }

        val button2 = findViewById<Button>(R.id.button2)
        button2.setOnClickListener {
            val textview5 = findViewById<TextView>(R.id.textView5)
            textview5.text = "Неправильно!"
            button2.setBackgroundColor(Color.RED)
        }
    }
}