package com.example.mimix.BottonNavigation

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.mimix.AppColors
import com.example.mimix1.GameLogic
import com.example.mimix.HightScore.HightScoreViewModel
import com.example.mimix.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    var showGameScreen by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            if (!showGameScreen) {
                BottomNavigation(navController = navController)
            }
        }
    ) {
        NavGraph(
            navHostController = navController,
            showGameScreen = showGameScreen,
            onShowGameScreenChange = { showGameScreen = it }
        )
    }
}

@Composable
fun GameScreen(
    onGameOver: (score: Int, isNewRecord: Boolean) -> Unit,
    onExitGame: () -> Unit,
    viewModel: HightScoreViewModel = viewModel(factory = HightScoreViewModel.factory)
) {
    val emojiList = listOf(
        R.drawable.emoji1, R.drawable.emoji2, R.drawable.emoji3,
        R.drawable.emoji4, R.drawable.emoji5
    )

    val gameLogic = remember { GameLogic(emojiList) }
    val scope = rememberCoroutineScope()

    var userInput by remember { mutableStateOf(listOf<Int>()) }
    var showingSequence by remember { mutableStateOf(true) }
    var currentIndex by remember { mutableStateOf(-1) }
    var showNextLevel by remember { mutableStateOf(false) }
    var isFirstLevel by remember { mutableStateOf(true) }
    var showExitDialog by remember { mutableStateOf(false) }

    LaunchedEffect(gameLogic.sequence, showingSequence) {
        if (showingSequence && gameLogic.sequence.isNotEmpty()) {
            if (!isFirstLevel) {
                showNextLevel = true
                delay(1500)
                showNextLevel = false
            }

            for (i in gameLogic.sequence.indices) {
                currentIndex = i
                delay(1000)
                currentIndex = -1
                delay(500)
            }
            showingSequence = false
            isFirstLevel = false
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            colors = CardDefaults.cardColors(containerColor = AppColors.Surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Рівень: ${gameLogic.level}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.Primary
                )
                Text(
                    text = "Рахунок: ${gameLogic.score}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.Primary
                )
                IconButton(
                    onClick = { showExitDialog = true },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.exit_game_icon),
                        contentDescription = "Вийти з гри",
                        tint = AppColors.Primary
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            when {
                showNextLevel -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = AppColors.Surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(32.dp)
                        ) {
                            Text(
                                text = "Рівень ${gameLogic.level}!",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = AppColors.Primary
                            )
                            Text(
                                text = "Приготуйтеся...",
                                fontSize = 16.sp,
                                color = AppColors.Secondary,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }
                }

                showingSequence && currentIndex >= 0 -> {
                    Card(
                        modifier = Modifier.size(200.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 16.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = AppColors.Surface)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Image(
                                painter = painterResource(id = gameLogic.sequence[currentIndex]),
                                contentDescription = null,
                                modifier = Modifier.size(160.dp)
                            )
                        }
                    }
                }

                !showingSequence -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = AppColors.Surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(20.dp)
                        ) {
                            Text(
                                text = "Ваша послідовність:",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium,
                                color = AppColors.OnSurface,
                                modifier = Modifier.padding(bottom = 12.dp)
                            )
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(userInput.size) { index ->
                                    Card(
                                        modifier = Modifier.size(60.dp),
                                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        colors = CardDefaults.cardColors(containerColor = AppColors.Primary.copy(alpha = 0.1f))
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Image(
                                                painter = painterResource(id = userInput[index]),
                                                contentDescription = null,
                                                modifier = Modifier.size(45.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = AppColors.Surface)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(5),
                    horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.wrapContentHeight()
                ) {
                    items(emojiList.size) { index ->
                        Card(
                            modifier = Modifier
                                .size(60.dp), // фіксований розмір для однаковості
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = if (!showingSequence && !showNextLevel) 8.dp else 2.dp
                            ),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (!showingSequence && !showNextLevel)
                                    AppColors.Primary.copy(alpha = 0.1f)
                                else Color.Gray.copy(alpha = 0.3f)
                            )
                        ) {
                            IconButton(
                                enabled = !showingSequence && !showNextLevel,
                                onClick = {
                                    val selected = emojiList[index]
                                    val nextInput = userInput + selected
                                    userInput = nextInput

                                    if (!gameLogic.checkUserInput(nextInput)) {
                                        scope.launch {
                                            val newRecord = viewModel.checkAndInsertHighScore(gameLogic.score)
                                            onGameOver(gameLogic.score, newRecord)
                                        }
                                    }
                                    else if (gameLogic.isLevelCompleted(nextInput)) {
                                        userInput = emptyList()
                                        gameLogic.onLevelCompleted()
                                        showingSequence = true
                                    }
                                },
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Image(
                                    painter = painterResource(id = emojiList[index]),
                                    contentDescription = null,
                                    modifier = Modifier.size(40.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = { Text("Вихід з гри") },
            text = { Text("Ви точно хочете вийти з гри?") },
            confirmButton = {
                TextButton(onClick = {
                    showExitDialog = false
                    onExitGame()
                }) {
                    Text("Так")
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text("Ні")
                }
            }
        )
    }

}
@Composable
fun GameOverScreen(
    score: Int,
    isNewRecord: Boolean,
    onRestart: () -> Unit,
    onExit: () -> Unit
) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Card(Modifier.padding(24.dp)) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(32.dp)
            ) {
                Text("Гра закінчена!", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                Spacer(Modifier.height(16.dp))
                Text("Ваш рахунок: $score", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.Gray)

                Spacer(modifier = Modifier.height(16.dp))

                if (isNewRecord) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color.Green.copy(alpha = 0.1f)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Вітаємо!!!!!!!!!! \nНовий рекорд!",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Gray,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    Text(
                        text = "Не вдалося потрапити до списку рекордів.\nСпробуйте ще раз!",
                        fontSize = 14.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Button(
                        onClick = onRestart,
                        modifier = Modifier
                            .width(120.dp)
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AppColors.Secondary,
                            contentColor = AppColors.OnSurface
                        )
                    ) {
                        Text("Знову", color = Color.White)
                    }

                    Button(
                        onClick = onExit,
                        modifier = Modifier
                            .width(120.dp)
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AppColors.Secondary,
                            contentColor = AppColors.OnSurface
                        )
                    ) {
                        Text("Вихід", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun GameContainer(onExitToHome: () -> Unit) {
    var gameOver by remember { mutableStateOf(false) }
    var lastScore by remember { mutableStateOf(0) }
    var isNewRecord by remember { mutableStateOf(false) }

    if (gameOver) {
        GameOverScreen(
            score = lastScore,
            isNewRecord = isNewRecord,
            onRestart = { gameOver = false; lastScore = 0 },
            onExit = { onExitToHome() }
        )
    } else {
        GameScreen(
            onGameOver = { score, newRecord ->
                lastScore = score
                isNewRecord = newRecord
                gameOver = true
            },
            onExitGame = { onExitToHome() }
        )
    }
}