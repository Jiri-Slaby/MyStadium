package com.example.mystadium.quiz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.mystadium.navigation.INavigationRouter
import com.airbnb.lottie.compose.*
import com.example.mystadium.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    navigation: INavigationRouter,
    navController: NavHostController,
    onQuizFinished: () -> Unit,
    viewModel: QuizViewModel = hiltViewModel()
) {
    val questions by viewModel.questions.collectAsState()
    val currentIndex by viewModel.currentIndex.collectAsState()
    val scoreCorrect by viewModel.scoreCorrect.collectAsState()
    val quizFinished by viewModel.quizFinished.collectAsState()
    val context = LocalContext.current

    var showResultDialog by remember { mutableStateOf(false) }
    var showAnimation by remember { mutableStateOf(false) }
    var animationRes by remember { mutableStateOf(R.raw.correct) } // vyber animace

    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(animationRes))
    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = 1,
        isPlaying = showAnimation,
        speed = 1.0f,
        restartOnPlay = true,
    )

    LaunchedEffect(progress) {
        if (progress == 1f && showAnimation) {
            showAnimation = false
            viewModel.nextQuestion()
        }
    }

    // Po skončení kvízu zavolat callback a zobrazit dialog
    LaunchedEffect(quizFinished) {
        if (quizFinished) {
            showResultDialog = true
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.quiz)) },
                navigationIcon = {
                    IconButton(onClick = { navigation.navigateToAccount() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(
                            R.string.back
                        ))
                    }
                }
            )
        }
    ) { innerPadding ->
        if (questions.isEmpty()) {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.loading))
            }
            return@Scaffold
        }

        if (showResultDialog) {
            AlertDialog(
                onDismissRequest = {},
                title = { Text(stringResource(R.string.quiz_finished_title)) },
                text = { Text(stringResource(R.string.quiz_finished_message, scoreCorrect, questions.size)) },
                confirmButton = {
                    TextButton(onClick = {
                        showResultDialog = false
                        navigation.navigateToAccount()
                    }) {
                        Text(stringResource(R.string.ok))
                    }
                }
            )
            return@Scaffold
        }

        val currentQuestion = questions.getOrNull(currentIndex)
        if (currentQuestion == null) {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.quiz_finished, scoreCorrect, currentIndex))
            }
            return@Scaffold
        }

        if (showAnimation) {
            Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                LottieAnimation(
                    composition,
                    progress,
                    modifier = Modifier.size(200.dp)
                )
            }
            return@Scaffold
        }

        Column(
            Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.score, scoreCorrect, currentIndex),
                style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = if (LocalContext.current.resources.configuration.locales[0].language == "en")
                    currentQuestion.questionTextEN else currentQuestion.questionText,
                style = MaterialTheme.typography.titleMedium
            )

            val answers = listOf(
                if (LocalContext.current.resources.configuration.locales[0].language == "en") currentQuestion.answer1EN else currentQuestion.answer1,
                if (LocalContext.current.resources.configuration.locales[0].language == "en") currentQuestion.answer2EN else currentQuestion.answer2,
                if (LocalContext.current.resources.configuration.locales[0].language == "en") currentQuestion.answer3EN else currentQuestion.answer3,
                if (LocalContext.current.resources.configuration.locales[0].language == "en") currentQuestion.answer4EN else currentQuestion.answer4,
            )

            answers.forEachIndexed { index, answerText ->
                Button(
                    onClick = {
                        val correct = viewModel.answerQuestion(index + 1)
                        animationRes = if (correct) R.raw.correct else R.raw.wrong
                        showAnimation = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !quizFinished  // po skončení kvízu vypnuto
                ) {
                    Text(answerText)
                }
            }
        }
    }
}