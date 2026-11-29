package com.jarvisleo.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(5, 10, 25)
        window.navigationBarColor = Color.BLACK

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 30, 28, 30)
            setBackgroundColor(Color.rgb(5, 10, 25))
        }

        val title = TextView(this).apply {
            text = "JARVIS LEO"
            textSize = 34f
            setTextColor(Color.rgb(0, 220, 255))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "YOUR PERSONAL AI ASSISTANT"
            textSize = 13f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "SYSTEM ONLINE"
            textSize = 17f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 25)
        }

        val input = EditText(this).apply {
            hint = "Ask JARVIS something..."
            setHintTextColor(Color.LTGRAY)
            setTextColor(Color.WHITE)
            setSingleLine(true)
        }

        val button = Button(this).apply {
            text = "ACTIVATE JARVIS"
            setOnClickListener {
                val question = input.text.toString()
                status.text = if (question.isBlank()) {
                    "HELLO! I AM JARVIS LEO."
                } else {
                    "COMMAND RECEIVED: $question"
                }
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(input)
        layout.addView(button)

        setContentView(layout)
    }
}
