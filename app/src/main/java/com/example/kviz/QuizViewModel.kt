package com.example.kviz

import androidx.lifecycle.ViewModel

class QuizViewModel : ViewModel() {
    var currentIndex = 0

    val questions = listOf(
        Question(R.string.question1, true),
        Question(R.string.question2, false),
        Question(R.string.question3, true),
        Question(R.string.question4, false),
        Question(R.string.question5, true)
    )

    fun nextQuestion() {
        currentIndex = (currentIndex + 1) % questions.size
    }

    fun prevQuestion() {
        currentIndex = if (currentIndex == 0) questions.size - 1 else currentIndex - 1
    }

    fun getCurrentQuestionResId(): Int {
        return questions[currentIndex].textResId
    }

    fun getCurrentAnswer(): Boolean {
        return questions[currentIndex].answer
    }
}
