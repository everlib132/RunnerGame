package com.example.runnergame

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.scale

@Composable
fun GameCanvas(
    state: GameState,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val scaleX = size.width / GameConfig.WORLD_WIDTH
        val scaleY = size.height / GameConfig.WORLD_HEIGHT

        scale(
            scaleX = scaleX,
            scaleY = scaleY,
            pivot = Offset.Zero
        ) {
            // 배경
            drawRect(
                color = Color(0xFF87CEEB),
                size = Size(
                    GameConfig.WORLD_WIDTH,
                    GameConfig.WORLD_HEIGHT
                )
            )

            // 바닥
            drawRect(
                color = Color(0xFF4CAF50),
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

            // 캐릭터
            drawRect(
                color = Color(0xFF1565C0),
                topLeft = Offset(
                    GameConfig.PLAYER_X,
                    state.playerY
                ),
                size = Size(
                    GameConfig.PLAYER_SIZE,
                    GameConfig.PLAYER_SIZE
                )
            )

            // 장애물
            drawRect(
                color = Color(0xFFE53935),
                topLeft = Offset(
                    state.obstacleX,
                    GameConfig.GROUND_Y -
                            GameConfig.OBSTACLE_HEIGHT
                ),
                size = Size(
                    GameConfig.OBSTACLE_WIDTH,
                    GameConfig.OBSTACLE_HEIGHT
                )
            )
        }
    }
}