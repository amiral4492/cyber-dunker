package com.cyberdunker.data.repository

import com.cyberdunker.data.local.DataStoreManager
import com.cyberdunker.domain.models.GameState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch

class GameRepository(private val dataStoreManager: DataStoreManager) {
    val gameState: Flow<GameState> = dataStoreManager.gameStateFlow
        .catch { emit(GameState()) }

    suspend fun save(state: GameState) {
        runCatching { dataStoreManager.save(state) }
    }
}
