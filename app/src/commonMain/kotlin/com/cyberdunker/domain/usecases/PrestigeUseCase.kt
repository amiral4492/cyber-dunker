package com.cyberdunker.domain.usecases

import com.cyberdunker.domain.models.GameState
import com.cyberdunker.domain.models.Upgrade

class PrestigeUseCase {
    operator fun invoke(state: GameState): GameState {
        if (!state.canPrestige) return state
        val newLevel = state.prestigeLevel + 1
        return GameState(
            prestigeLevel = newLevel,
            prestigeMultiplier = 1.0 + newLevel * 0.5,
            upgrades = Upgrade.initialList()
        )
    }
}
