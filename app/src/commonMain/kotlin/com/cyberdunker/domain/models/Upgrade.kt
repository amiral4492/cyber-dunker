package com.cyberdunker.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class Upgrade(
    val id: String,
    val name: String,
    val description: String,
    val baseCost: Long,
    val level: Int = 0,
    val type: UpgradeType,
    val basePower: Long
) {
    val currentCost: Long get() = (baseCost * Math.pow(1.15, level.toDouble())).toLong()
    val totalPower: Long get() = basePower * level

    companion object {
        fun initialList() = listOf(
            Upgrade("click_boost", "Baskets Propulseurs", "+1 par clic", 10L, 0, UpgradeType.CLICK, 1L),
            Upgrade("glitch_hands", "Gants de Hacking", "+5 par clic", 100L, 0, UpgradeType.CLICK, 5L),
            Upgrade("cyber_vision", "Vision Partagée", "+20 par clic", 1_000L, 0, UpgradeType.CLICK, 20L),
            Upgrade("sonic_dunk", "Dunk Sonique", "+100 par clic", 10_000L, 0, UpgradeType.CLICK, 100L),
            Upgrade("fan_bot", "Bot de Streaming", "+1 DF/s", 50L, 0, UpgradeType.AUTO, 1L),
            Upgrade("ai_fan", "Fan IA", "+5 DF/s", 500L, 0, UpgradeType.AUTO, 5L),
            Upgrade("neural_net", "Réseau Neuronal", "+20 DF/s", 5_000L, 0, UpgradeType.AUTO, 20L),
            Upgrade("data_swarm", "Essaim de Données", "+100 DF/s", 50_000L, 0, UpgradeType.AUTO, 100L)
        )
    }
}

@Serializable
enum class UpgradeType { CLICK, AUTO }
