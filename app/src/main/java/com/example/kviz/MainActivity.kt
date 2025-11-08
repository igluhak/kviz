package com.example.kviz

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var questionTextView: TextView
    private lateinit var trueButton: Button
    private lateinit var falseButton: Button
    private lateinit var nextButton: Button
    private lateinit var prevButton: Button

    private val quizViewModel: QuizViewModel by viewModels()
    private val TAG = "MainActivityLifecycle"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate() pozvan")
        setContentView(R.layout.activity_main)

        questionTextView = findViewById(R.id.question_text)
        trueButton = findViewById(R.id.true_button)
        falseButton = findViewById(R.id.false_button)
        nextButton = findViewById(R.id.next_button)
        prevButton = findViewById(R.id.prev_button)
        val helpButton: Button = findViewById(R.id.help_button)

        updateQuestion()

        trueButton.setOnClickListener { checkAnswer(true) }
        falseButton.setOnClickListener { checkAnswer(false) }
        nextButton.setOnClickListener {
            quizViewModel.nextQuestion()
            updateQuestion()
        }
        prevButton.setOnClickListener {
            quizViewModel.prevQuestion()
            updateQuestion()
        }

        // ✅ Pokretanje HelpActivity
        helpButton.setOnClickListener {
            val intent = Intent(this, HelpActivity::class.java)
            intent.putExtra(HelpActivity.EXTRA_ANSWER_IS_TRUE, quizViewModel.getCurrentAnswer())
            startActivity(intent)
        }
    }

    private fun updateQuestion() {
        val questionResId = quizViewModel.getCurrentQuestionResId()
        questionTextView.setText(questionResId)
    }

    private fun checkAnswer(userAnswer: Boolean) {
        val correctAnswer = quizViewModel.getCurrentAnswer()
        val messageResId = if (userAnswer == correctAnswer) {
            R.string.correct_toast
        } else {
            R.string.incorrect_toast
        }
        Toast.makeText(this, messageResId, Toast.LENGTH_SHORT).show()
    }
}
