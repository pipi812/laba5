package com.example.laba5

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.LinearLayout
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rButton: Button = findViewById(R.id.red_button)
        val yButton: Button = findViewById(R.id.yellow_button)
        val gButton: Button = findViewById(R.id.green_button)
        val textView: TextView = findViewById(R.id.textView)
        // Вот здесь мы поменяли тип на LinearLayout
        val rLayout: LinearLayout = findViewById(R.id.root_layout)

        rButton.setOnClickListener {
            textView.text = "Красный"
            rLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor))
        }

        yButton.setOnClickListener {
            textView.text = "Желтый"
            rLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.yellowColor))
        }

        gButton.setOnClickListener {
            textView.text = "Зеленый"
            rLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.greenColor))
        }
    }
}
