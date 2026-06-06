package com.cyberdunker.domain.usecases

import com.cyberdunker.domain.models.GameState

class AutoHackerUseCase {
    operator fun invoke(state: GameState, deltaMs: Long): GameState {
        if (state.dataFamePerSecond == 0L) return state
        val gained = state.dataFamePerSecond * deltaMs / 1000L
        if (gained <= 0L) return state
        return state.copy(
            dataFame = state.dataFame + gained,
            totalDataFame = state.totalDataFame + gained
        )
    }
}
