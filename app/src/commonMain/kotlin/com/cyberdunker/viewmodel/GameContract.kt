package com.cyberdunker.viewmodel

import com.cyberdunker.domain.models.GameState

object GameContract {
    data class State(
        val gameState: GameState = GameState(),
        val isLoading: Boolean = true,
        val floatingTexts: List<FloatingTextData> = emptyList(),
        val onomatopees: List<OnomaData> = emptyList(),
        val ballEffect: BallEffect = BallEffect.NORMAL
    )

    data class FloatingTextData(val id: Long, val text: String, val isCritical: Boolean)

    enum class BallEffect { NORMAL, CRITICAL, POWER }

    data class OnomaData(
        val id: Long,
        val text: String,
        val offsetX: Float,
        val offsetY: Float,
        val style: BallEffect
    )

    sealed class Intent {
        object Dunk : Intent()
        data class BuyUpgrade(val upgradeId: String) : Intent()
        object Prestige : Intent()
        data class DismissFloatingText(val id: Long) : Intent()
        data class DismissOnoma(val id: Long) : Intent()
    }
}
