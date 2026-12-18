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

    // 게임 진행 시간에 따른 난이도 증가
    val obstacleSpeed = (
            GameConfig.OBSTACLE_SPEED +
                    elapsedTime * GameConfig.SPEED_INCREASE
            ).coerceAtMost(GameConfig.MAX_OBSTACLE_SPEED)

    // 장애물 이동
    var obstacleX = state.obstacleX -
            obstacleSpeed * deltaTime

    // 장애물 재등장
    if (obstacleX + GameConfig.OBSTACLE_WIDTH < 0f) {
        obstacleX = GameConfig.WORLD_WIDTH
    }

    // 캐릭터와 장애물 충돌 판정
    val isCollision = checkCollision(
        playerY,
        obstacleX
    )

    // 게임 진행 상태 결정
    val status = if (isCollision) {
        GameStatus.GAME_OVER
    } else {
        state.status
    }

    return state.copy(
        status = status,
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

fun checkCollision(
    playerY: Float,
    obstacleX: Float
): Boolean {
    val playerLeft = GameConfig.PLAYER_X
    val playerRight = playerLeft + GameConfig.PLAYER_SIZE
    val playerTop = playerY
    val playerBottom = playerTop + GameConfig.PLAYER_SIZE

    val obstacleLeft = obstacleX
    val obstacleRight = obstacleLeft + GameConfig.OBSTACLE_WIDTH
    val obstacleTop =
        GameConfig.GROUND_Y - GameConfig.OBSTACLE_HEIGHT
    val obstacleBottom = GameConfig.GROUND_Y

    return playerLeft < obstacleRight &&
            playerRight > obstacleLeft &&
            playerTop < obstacleBottom &&
            playerBottom > obstacleTop
}