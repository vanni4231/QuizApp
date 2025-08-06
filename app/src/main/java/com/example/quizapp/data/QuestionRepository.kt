package com.example.quizapp.data
object QuestionRepository {
    private val apiService: ApiService = ApiService.create()

    suspend fun fetchQuestions(): List<Question> {
        return try {
            val response = apiService.getQuestions()
            response
        } catch (e: Exception) {
            emptyList()
        }
    }
}