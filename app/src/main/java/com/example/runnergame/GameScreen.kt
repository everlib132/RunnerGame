package com.example.runnergame

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.util.Log
import kotlinx.coroutines.isActive
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner

@Composable
fun GameScreen(
    modifier: Modifier = Modifier
) {
    var gameState by remember {
        mutableStateOf(GameState())
    }

    val lifecycleOwner = LocalLifecycleOwner.current

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE ||
                event == Lifecycle.Event.ON_RESUME ||
                event == Lifecycle.Event.ON_STOP
            ) {
                Log.d(
                    "GameLoop",
                    "Lifecycle: $event, Status: ${gameState.status}"
                )
            }

            if (event == Lifecycle.Event.ON_PAUSE &&
                gameState.status == GameStatus.PLAYING
            ) {
                gameState = gameState.copy(
                    status = GameStatus.PAUSED
                )

                Log.d(
                    "GameLoop",
                    "AUTO_PAUSE: ${gameState.status}"
                )
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)

        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    LaunchedEffect(gameState.status) {
        if (gameState.status == GameStatus.PLAYING) {
            Log.d("GameLoop", "START")

            try {
                var previousTime = withFrameNanos { it }

                while (isActive &&
                    gameState.status == GameStatus.PLAYING
                ) {
                    val currentTime = withFrameNanos { it }

                    val deltaTime = (
                            (currentTime - previousTime) /
                                    1_000_000_000f
                            ).coerceIn(0f, 0.05f)

                    previousTime = currentTime

                    if (gameState.status == GameStatus.PLAYING) {
                        gameState = updateGame(
                            gameState,
                            deltaTime
                        )
                    }
                }
            } finally {
                Log.d("GameLoop", "STOP")
            }
        }
    }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        GameCanvas(
            state = gameState,
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures(
                        onTap = {
                            gameState = jump(gameState)
                        }
                    )
                }
        )

        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(20.dp)
        ) {
            Text(
                text = "SCORE",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF37474F)
            )

            Text(
                text = gameState.score.toString(),
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF263238)
            )
        }

        when (gameState.status) {
            GameStatus.READY -> {
                Column(
                    modifier = Modifier.align(
                        Alignment.Center
                    ),
                    horizontalAlignment =
                        Alignment.CenterHorizontally,
                    verticalArrangement =
                        Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "RUNNER GAME",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text("장애물을 점프로 피하세요!")

                    Button(
                        onClick = {
                            gameState = GameState(
                                status = GameStatus.PLAYING
                            )
                        }
                    ) {
                        Text("게임 시작")
                    }
                }
            }

            GameStatus.PLAYING -> {
                Button(
                    onClick = {
                        gameState = gameState.copy(
                            status = GameStatus.PAUSED
                        )
                    },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp)
                ) {
                    Text("정지")
                }
            }

            GameStatus.PAUSED -> {
                Column(
                    modifier = Modifier.align(
                        Alignment.Center
                    ),
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "일시정지",
                        fontSize = 32.sp
                    )

                    Button(
                        onClick = {
                            gameState = gameState.copy(
                                status = GameStatus.PLAYING
                            )
                        }
                    ) {
                        Text("계속하기")
                    }
                }
            }

            GameStatus.GAME_OVER -> {
                Column(
                    modifier = Modifier.align(
                        Alignment.Center
                    ),
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "GAME OVER",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text("최종 점수: ${gameState.score}")

                    Button(
                        onClick = {
                            gameState = GameState(
                                status = GameStatus.PLAYING
                            )
                        }
                    ) {
                        Text("다시 시작")
                    }
                }
            }
        }
    }
}