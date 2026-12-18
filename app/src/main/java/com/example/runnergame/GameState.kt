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

fun updateGame(
    state: GameState,
    deltaTime: Float
): GameState {
    val elapsedTime = state.elapsedTime + deltaTime

    var obstacleX = state.obstacleX -
            GameConfig.OBSTACLE_SPEED * deltaTime

    if (obstacleX + GameConfig.OBSTACLE_WIDTH < 0f) {
        obstacleX = GameConfig.WORLD_WIDTH
    }

    return state.copy(
        obstacleX = obstacleX,
        elapsedTime = elapsedTime,
        score = elapsedTime.toInt()
    )
}