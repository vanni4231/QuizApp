package com.example.quizapp.model

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import androidx.lifecycle.viewModelScope
import com.example.quizapp.data.Question
import com.example.quizapp.data.QuestionRepository
import kotlinx.coroutines.launch

class QuizViewModel : ViewModel() {

    private val _correctAnswers = MutableStateFlow(0)
    val correctAnswers: StateFlow<Int> = _correctAnswers

    private val _skippedQuestions = MutableStateFlow(0)
    val skippedQuestions: StateFlow<Int> = _skippedQuestions

    private val _longestStreak = MutableStateFlow(0)
    val longestStreak: StateFlow<Int> = _longestStreak

    val totalQuestions: Int
        get() = _questions.value.size

    private val _questions = MutableStateFlow<List<Question>>(emptyList())
    val questions: StateFlow<List<Question>> = _questions

    init {
        fetchQuestions()
    }

    private fun fetchQuestions() {
        viewModelScope.launch {
            try {
                val fetchedQuestions = QuestionRepository.fetchQuestions()
                println("Fetched Questions: $fetchedQuestions") // Debug log
                println("Initial Correct Answers: ${_correctAnswers.value}")
                println("Initial Skipped Questions: ${_skippedQuestions.value}")
                println("Initial Longest Streak: ${_longestStreak.value}")
                println("Total Questions: ${fetchedQuestions.size}")
                _questions.value = fetchedQuestions
            } catch (e: Exception) {
                println("Exception occurred: ${e.message}")
                _questions.value = emptyList() // Fallback to an empty list
            }
        }
    }
    // Removed misplaced code block

    private val _streakCount = MutableStateFlow(0)
    private val _streakBadgeActivated = MutableStateFlow(false)
    val streakBadgeActivated: StateFlow<Boolean> = _streakBadgeActivated
    val streakCount: StateFlow<Int> = _streakCount

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex

    fun updateStreak(isCorrect: Boolean) {
        if (isCorrect) {
            _streakCount.update {
                val newStreak = it + 1
                if (newStreak > _longestStreak.value) {
                    _longestStreak.value = newStreak
                }
                if (newStreak == 3) {
                    println("Streak Badge Activated!")
                    _streakBadgeActivated.value = true
                }
                newStreak
            }
            println("Before incrementing correctAnswers: ${_correctAnswers.value}")
            _correctAnswers.update { it + 1 }
            println("After incrementing correctAnswers: ${_correctAnswers.value}")
        } else {
            _streakCount.update {
                _streakBadgeActivated.value = false
                0
            }
            println("Before incrementing skippedQuestions: ${_skippedQuestions.value}")
            _skippedQuestions.update { it + 1 }
            println("After incrementing skippedQuestions: ${_skippedQuestions.value}")
        }
    }

    fun resetQuiz() {
        _streakCount.update { 0 }
        _currentQuestionIndex.update { 0 }
        _correctAnswers.update { 0 }
        _skippedQuestions.update { 0 }
        _longestStreak.update { 0 }
    }

    fun moveToNextQuestion() {
        _currentQuestionIndex.update { it + 1 }
    }
}