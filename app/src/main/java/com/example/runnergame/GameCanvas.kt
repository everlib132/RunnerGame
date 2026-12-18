package com.example.runnergame

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.scale
import android.util.Log
import androidx.compose.ui.graphics.drawscope.translate
import kotlin.math.min

@Composable
fun GameCanvas(
    state: GameState,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val scaleX = size.width / GameConfig.WORLD_WIDTH
        val scaleY = size.height / GameConfig.WORLD_HEIGHT

        val uniformScale = min(scaleX, scaleY)

        val offsetX = (
                size.width -
                        GameConfig.WORLD_WIDTH * uniformScale
                ) / 2f

        val offsetY = (
                size.height -
                        GameConfig.WORLD_HEIGHT * uniformScale
                ) / 2f

        if (state.status == GameStatus.READY) {
            Log.d(
                "GameScale",
                "Canvas: ${size.width} x ${size.height}, " +
                        "uniformScale: $uniformScale, " +
                        "offsetX: $offsetX, offsetY: $offsetY"
            )
        }

// 화면 여백 배경색
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF74B9FF),
                    Color(0xFF74B9FF),
                    Color(0xFFC49A6C),
                    Color(0xFFC49A6C)
                )
            )
        )

        translate(
            left = offsetX,
            top = offsetY
        ) {
            scale(
                scale = uniformScale,
                pivot = Offset.Zero
            ) {

                // 하늘 배경
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF74B9FF),
                            Color(0xFFFFE0B2)
                        ),
                        startY = 0f,
                        endY = GameConfig.GROUND_Y
                    ),
                    size = Size(
                        GameConfig.WORLD_WIDTH,
                        GameConfig.WORLD_HEIGHT
                    )
                )

                // 태양
                drawCircle(
                    color = Color(0xFFFFD54F),
                    radius = 100f,
                    center = Offset(850f, 400f)
                )

                // 구름
                for (i in 0..3) {
                    val cloudX = (
                            i * 350f -
                                    state.elapsedTime * 25f
                            ) % 1400f

                    val x = if (cloudX < -200f) {
                        cloudX + 1400f
                    } else {
                        cloudX
                    }

                    drawCircle(
                        color = Color.White,
                        radius = 60f,
                        center = Offset(x, 550f)
                    )

                    drawCircle(
                        color = Color.White,
                        radius = 80f,
                        center = Offset(x + 70f, 520f)
                    )

                    drawCircle(
                        color = Color.White,
                        radius = 55f,
                        center = Offset(x + 140f, 550f)
                    )
                }

                // 바닥
                drawRect(
                    color = Color(0xFFC49A6C),
                    topLeft = Offset(
                        0f,
                        GameConfig.GROUND_Y
                    ),
                    size = Size(
                        GameConfig.WORLD_WIDTH,
                        GameConfig.WORLD_HEIGHT -
                                GameConfig.GROUND_Y
                    )
                )

                // 바닥 표면
                drawRect(
                    color = Color(0xFF795548),
                    topLeft = Offset(
                        0f,
                        GameConfig.GROUND_Y
                    ),
                    size = Size(
                        GameConfig.WORLD_WIDTH,
                        20f
                    )
                )

                // 움직이는 바닥 무늬
                for (i in 0..12) {
                    val groundX = (
                            i * 100f -
                                    state.elapsedTime * 300f
                            ) % 1300f

                    val x = if (groundX < 0f) {
                        groundX + 1300f
                    } else {
                        groundX
                    }

                    drawRect(
                        color = Color(0xFFA67C52),
                        topLeft = Offset(
                            x,
                            GameConfig.GROUND_Y + 80f
                        ),
                        size = Size(45f, 15f)
                    )
                }

                // 캐릭터 위치
                val px = GameConfig.PLAYER_X
                val py = state.playerY

                // 캐릭터 몸체
                drawRect(
                    color = Color(0xFF37474F),
                    topLeft = Offset(px, py),
                    size = Size(
                        GameConfig.PLAYER_SIZE,
                        GameConfig.PLAYER_SIZE
                    )
                )

                // 캐릭터 얼굴
                drawRect(
                    color = Color(0xFF80DEEA),
                    topLeft = Offset(
                        px + 15f,
                        py + 15f
                    ),
                    size = Size(70f, 40f)
                )

                // 눈
                drawRect(
                    color = Color.Black,
                    topLeft = Offset(
                        px + 55f,
                        py + 25f
                    ),
                    size = Size(15f, 20f)
                )

                // 캐릭터 하단 장식
                drawRect(
                    color = Color(0xFF607D8B),
                    topLeft = Offset(
                        px + 10f,
                        py + 75f
                    ),
                    size = Size(80f, 15f)
                )

                // 장애물 위치
                val ox = state.obstacleX
                val oy = GameConfig.GROUND_Y -
                        GameConfig.OBSTACLE_HEIGHT

                // 장애물 몸체
                drawRect(
                    color = Color(0xFF2E7D32),
                    topLeft = Offset(ox, oy),
                    size = Size(
                        GameConfig.OBSTACLE_WIDTH,
                        GameConfig.OBSTACLE_HEIGHT
                    )
                )

                // 장애물 밝은 부분
                drawRect(
                    color = Color(0xFF66BB6A),
                    topLeft = Offset(
                        ox + 10f,
                        oy + 10f
                    ),
                    size = Size(15f, 100f)
                )

                // 장애물 가시
                for (i in 0..3) {
                    drawRect(
                        color = Color(0xFF1B5E20),
                        topLeft = Offset(
                            ox + 45f,
                            oy + 15f + i * 25f
                        ),
                        size = Size(20f, 5f)
                    )
                }
            }
        }
    }
}