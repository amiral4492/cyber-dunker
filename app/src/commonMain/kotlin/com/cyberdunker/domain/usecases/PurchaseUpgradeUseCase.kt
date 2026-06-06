package com.cyberdunker.domain.usecases

import com.cyberdunker.domain.models.GameState
import com.cyberdunker.domain.models.Upgrade
import com.cyberdunker.domain.models.UpgradeType

class PurchaseUpgradeUseCase {
    operator fun invoke(state: GameState, upgradeId: String): GameState {
        val upgrade = state.upgrades.find { it.id == upgradeId } ?: return state
        if (state.dataFame < upgrade.currentCost) return state
        val updated = state.upgrades.map { if (it.id == upgradeId) it.copy(level = it.level + 1) else it }
        return state.copy(
            dataFame = state.dataFame - upgrade.currentCost,
            upgrades = updated,
            clickPower = 1L + updated.filter { it.type == UpgradeType.CLICK }.sumOf { it.totalPower },
            autoHackerPower = updated.filter { it.type == UpgradeType.AUTO }.sumOf { it.totalPower }
        )
    }
}
