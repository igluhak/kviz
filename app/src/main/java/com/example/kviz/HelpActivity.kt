package com.example.kviz

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HelpActivity : AppCompatActivity() {

    private lateinit var answerTextView: TextView
    private lateinit var backButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_help)

        answerTextView = findViewById(R.id.answer_text)
        backButton = findViewById(R.id.back_button)

        val answerIsTrue = intent.getBooleanExtra(EXTRA_ANSWER_IS_TRUE, false)
        val text = if (answerIsTrue) "Točan odgovor je: TOČNO" else "Točan odgovor je: NETOČNO"
        answerTextView.text = text

        backButton.setOnClickListener {
            finish()
        }
    }

    companion object {
        const val EXTRA_ANSWER_IS_TRUE = "com.example.kviz.answer_is_true"
    }
}
