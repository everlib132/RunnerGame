package com.example.runnergame

enum class GameStatus {
    READY,
    PLAYING,
    PAUSED,
    GAME_OVER
}

data class GameState(
    val status: GameStatus = GameStatus.READY,

    val playerY: Float =
        GameConfig.GROUND_Y - GameConfig.PLAYER_SIZE,

    val playerVelocityY: Float = 0f,

    val obstacleX: Float = GameConfig.WORLD_WIDTH,

    val score: Int = 0,

    val elapsedTime: Float = 0f
)