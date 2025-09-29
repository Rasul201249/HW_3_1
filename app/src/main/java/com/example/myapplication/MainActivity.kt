package com.example.myapplication  // Убедись, что это соответствует твоему package

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var counter = 0  // Счётчик

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)  // ← обязательно со скобками ()
        setContentView(R.layout.activity_main)  // Подключаем разметку activity_main.xml

        // Находим элементы по ID
        val textView = findViewById<TextView>(R.id.textCounter)
        val button = findViewById<Button>(R.id.buttonIncrement)

        // Обработка нажатия на кнопку
        button.setOnClickListener {
            counter++
            textView.text = counter.toString()
        }
    }
}


