package com.cyberdunker.domain.usecases

import com.cyberdunker.domain.models.GameState
import kotlin.random.Random

class PerformDunkUseCase {
    operator fun invoke(state: GameState): GameState {
        val isCritical = Random.nextDouble() < GameState.CRITICAL_CHANCE
        val gain = if (isCritical) state.effectiveClickPower * 2 else state.effectiveClickPower
        return state.copy(
            dataFame = state.dataFame + gain,
            totalDataFame = state.totalDataFame + gain,
            isCriticalHit = isCritical
        )
    }
}
