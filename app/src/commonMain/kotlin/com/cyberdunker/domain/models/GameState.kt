package com.cyberdunker.domain.models

data class GameState(
    val dataFame: Long = 0L,
    val totalDataFame: Long = 0L,
    val clickPower: Long = 1L,
    val autoHackerPower: Long = 0L,
    val prestigeLevel: Int = 0,
    val prestigeMultiplier: Double = 1.0,
    val upgrades: List<Upgrade> = Upgrade.initialList(),
    val isCriticalHit: Boolean = false
) {
    val dataFamePerSecond: Long get() = (autoHackerPower * prestigeMultiplier).toLong()
    val effectiveClickPower: Long get() = (clickPower * prestigeMultiplier).toLong()
    val canPrestige: Boolean get() = totalDataFame >= PRESTIGE_THRESHOLD

    companion object {
        const val PRESTIGE_THRESHOLD = 1_000_000L
        const val CRITICAL_CHANCE = 0.05
    }
}
