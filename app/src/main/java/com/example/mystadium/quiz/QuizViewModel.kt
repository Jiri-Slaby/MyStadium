package com.example.mystadium.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mystadium.database.Question
import com.example.mystadium.database.QuestionRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val repository: QuestionRepositoryImpl
): ViewModel() {

    private val _questions = MutableStateFlow<List<Question>>(emptyList())
    val questions: StateFlow<List<Question>> = _questions

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex: StateFlow<Int> = _currentIndex

    private val _scoreCorrect = MutableStateFlow(0)
    val scoreCorrect: StateFlow<Int> = _scoreCorrect

    val totalQuestions: Int
        get() = _questions.value.size

    init {
        viewModelScope.launch {
            repository.getAllQuestions()
                .map { it.shuffled() } // náhodné pořadí
                .collect {
                    _questions.value = it
                }
        }
    }

    private val _quizFinished = MutableStateFlow(false)
    val quizFinished: StateFlow<Boolean> = _quizFinished.asStateFlow()

    fun answerQuestion(selectedAnswer: Int): Boolean {
        val currentQuestion = _questions.value.getOrNull(_currentIndex.value) ?: return false
        val isCorrect = selectedAnswer == currentQuestion.rightAnswer
        if (isCorrect) {
            _scoreCorrect.value += 1
        }
        return isCorrect
    }

    fun resetQuiz() {
        _scoreCorrect.value = 0
        _currentIndex.value = 0
        _questions.value = _questions.value.shuffled()
    }
    fun nextQuestion() {
        val nextIndex = _currentIndex.value + 1
        if (nextIndex >= _questions.value.size) {
            _quizFinished.value = true
        } else {
            _currentIndex.value = nextIndex
        }
    }
}