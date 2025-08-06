package com.example.quizapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.quizapp.model.QuizViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestionScreen(
    viewModel: QuizViewModel,
    onOptionSelected: (Int) -> Unit,
    onQuizCompleted: () -> Unit
) {
    val questions by viewModel.questions.collectAsState()
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var showCorrectAnswer by remember { mutableStateOf(false) }
    var triggerNextQuestion by remember { mutableStateOf(false) }
    val streakBadgeActivated by viewModel.streakBadgeActivated.collectAsState()

    if (triggerNextQuestion || selectedOption != null) {
        LaunchedEffect(currentQuestionIndex, triggerNextQuestion) {
            if (triggerNextQuestion) {
                delay(2000)
            }
            if (currentQuestionIndex < questions.size - 1) {
                currentQuestionIndex++
                selectedOption = null
                showCorrectAnswer = false
            } else {
                onQuizCompleted()
            }
            triggerNextQuestion = false
        }
    }

    if (questions.isEmpty()) return

    val currentQuestion = questions[currentQuestionIndex]
    val totalQuestions = questions.size

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Questions", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Black
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Progress Info
            Text(
                text = "Question ${currentQuestionIndex + 1} of $totalQuestions",
                color = Color.White,
                fontSize = 16.sp
            )

            // Progress Bar
            LinearProgressIndicator(
                progress = (currentQuestionIndex + 1f) / totalQuestions,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = Color.Green,
                trackColor = Color.DarkGray
            )

            // Question
            Text(
                text = currentQuestion.question,
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            // Options
            currentQuestion.options.forEachIndexed { index, option ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = Color.Gray,
                            shape = RoundedCornerShape(8.dp)
                        )
                        .padding(12.dp)
                        .clickable(enabled = selectedOption == null) {
                            selectedOption = index
                            showCorrectAnswer = true
                            viewModel.updateStreak(index == currentQuestion.correctOptionIndex)
                            onOptionSelected(index)
                            triggerNextQuestion = true
                        }
                ) {
                    Text(
                        text = option,
                        color = Color.White,
                        fontSize = 16.sp
                    )
                }
            }

            if (showCorrectAnswer) {
                Text(
                    text = "Correct Answer: ${currentQuestion.options[currentQuestion.correctOptionIndex]}",
                    color = Color.Green,
                    modifier = Modifier.padding(top = 16.dp)
                )
                selectedOption?.let {
                    Text(
                        text = "Your Answer: ${currentQuestion.options[it]}",
                        color = Color.Cyan,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (selectedOption == null) {
                        println("Skip button pressed: Marking question as skipped")
                        viewModel.updateStreak(false) // Mark as skipped
                    }
                    if (currentQuestionIndex < totalQuestions - 1) {
                        currentQuestionIndex++
                        selectedOption = null
                        showCorrectAnswer = false
                    } else {
                        onQuizCompleted()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
            ) {
                Text("Skip", color = Color.White)
            }
            if (streakBadgeActivated) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🎉 Streak Badge Activated! 🎉",
                        color = Color.Yellow,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
