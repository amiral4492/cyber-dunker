package com.cyberdunker.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import com.cyberdunker.domain.models.GameState
import com.cyberdunker.domain.models.Upgrade
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class DataStoreManager(private val dataStore: DataStore<Preferences>) {
    companion object {
        val KEY_DATA_FAME = longPreferencesKey("data_fame")
        val KEY_TOTAL = longPreferencesKey("total_data_fame")
        val KEY_CLICK = longPreferencesKey("click_power")
        val KEY_AUTO = longPreferencesKey("auto_power")
        val KEY_PRESTIGE_LVL = intPreferencesKey("prestige_level")
        val KEY_PRESTIGE_MUL = floatPreferencesKey("prestige_multiplier")
        val KEY_UPGRADES = stringPreferencesKey("upgrades_json")
    }

    val gameStateFlow: Flow<GameState> = dataStore.data.map { p ->
        val upgrades = p[KEY_UPGRADES]?.let {
            runCatching { Json.decodeFromString<List<Upgrade>>(it) }.getOrNull()
        } ?: Upgrade.initialList()
        GameState(
            dataFame = p[KEY_DATA_FAME] ?: 0L,
            totalDataFame = p[KEY_TOTAL] ?: 0L,
            clickPower = p[KEY_CLICK] ?: 1L,
            autoHackerPower = p[KEY_AUTO] ?: 0L,
            prestigeLevel = p[KEY_PRESTIGE_LVL] ?: 0,
            prestigeMultiplier = (p[KEY_PRESTIGE_MUL] ?: 1.0f).toDouble(),
            upgrades = upgrades
        )
    }

    suspend fun save(state: GameState) {
        dataStore.edit { p ->
            p[KEY_DATA_FAME] = state.dataFame
            p[KEY_TOTAL] = state.totalDataFame
            p[KEY_CLICK] = state.clickPower
            p[KEY_AUTO] = state.autoHackerPower
            p[KEY_PRESTIGE_LVL] = state.prestigeLevel
            p[KEY_PRESTIGE_MUL] = state.prestigeMultiplier.toFloat()
            p[KEY_UPGRADES] = Json.encodeToString(state.upgrades)
        }
    }
}
