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

    // 캐릭터 중력 및 이동 계산
    var playerVelocityY = state.playerVelocityY +
            GameConfig.GRAVITY * deltaTime

    var playerY = state.playerY +
            playerVelocityY * deltaTime

    val groundY =
        GameConfig.GROUND_Y - GameConfig.PLAYER_SIZE

    // 바닥 충돌 처리
    if (playerY >= groundY) {
        playerY = groundY
        playerVelocityY = 0f
    }

    // 장애물 이동
    var obstacleX = state.obstacleX -
            GameConfig.OBSTACLE_SPEED * deltaTime

    // 장애물 재등장
    if (obstacleX + GameConfig.OBSTACLE_WIDTH < 0f) {
        obstacleX = GameConfig.WORLD_WIDTH
    }

    return state.copy(
        playerY = playerY,
        playerVelocityY = playerVelocityY,
        obstacleX = obstacleX,
        elapsedTime = elapsedTime,
        score = elapsedTime.toInt()
    )
}

fun jump(state: GameState): GameState {
    val groundY =
        GameConfig.GROUND_Y - GameConfig.PLAYER_SIZE

    if (state.status != GameStatus.PLAYING) {
        return state
    }

    if (state.playerY >= groundY) {
        return state.copy(
            playerVelocityY = GameConfig.JUMP_SPEED
        )
    }

    return state
}