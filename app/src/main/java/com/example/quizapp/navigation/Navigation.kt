package com.example.quizapp.navigation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quizapp.ui.QuestionScreen
import com.example.quizapp.ui.ResultsScreen
import com.example.quizapp.ui.SplashScreen
import com.example.quizapp.model.QuizViewModel

@Composable
fun QuizApp() {
    val navController: NavHostController = rememberNavController()
    val viewModel: QuizViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(navController = navController, viewModel = viewModel)
        }
        composable("question") {
            QuestionScreen(
                viewModel = viewModel,
                onOptionSelected = { selectedOption ->
                },
                onQuizCompleted = {
                    navController.navigate("results")
                }
            )
        }
        composable("results") {
            val totalQuestions = viewModel.totalQuestions
            val skippedQuestions by viewModel.skippedQuestions.collectAsState()
            val longestStreak by viewModel.longestStreak.collectAsState()
            val correctAnswers by viewModel.correctAnswers.collectAsState()

            ResultsScreen(
                totalQuestions = totalQuestions,
                skippedQuestions = skippedQuestions,
                longestStreak = longestStreak,
                correctAnswers = correctAnswers,
                onRestartQuiz = {
                    viewModel.resetQuiz()
                    navController.navigate("splash") {
                        popUpTo("splash") { inclusive = true }
                    }
                }
            )
        }
    }
}
