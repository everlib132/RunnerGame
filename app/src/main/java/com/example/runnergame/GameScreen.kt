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

@Composable
fun GameScreen(
    modifier: Modifier = Modifier
) {
    var gameState by remember {
        mutableStateOf(GameState())
    }

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        GameCanvas(
            state = gameState,
            modifier = Modifier.fillMaxSize()
        )

        Text(
            text = "SCORE: ${gameState.score}",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(24.dp)
        )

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