package com.cyberdunker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cyberdunker.data.repository.GameRepository
import com.cyberdunker.domain.usecases.*
import com.cyberdunker.viewmodel.GameContract.BallEffect
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import kotlin.random.Random

class GameViewModel(
    private val repository: GameRepository,
    private val performDunk: PerformDunkUseCase,
    private val purchaseUpgrade: PurchaseUpgradeUseCase,
    private val autoHacker: AutoHackerUseCase,
    private val prestige: PrestigeUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GameContract.State())
    val state: StateFlow<GameContract.State> = _state.asStateFlow()

    private var floatingId = 0L
    private var lastTick = currentTimeMs()

    init { loadGame(); startAutoHacker(); startAutoSave() }

    fun onIntent(intent: GameContract.Intent) = when (intent) {
        is GameContract.Intent.Dunk -> handleDunk()
        is GameContract.Intent.BuyUpgrade -> handleBuyUpgrade(intent.upgradeId)
        is GameContract.Intent.Prestige -> handlePrestige()
        is GameContract.Intent.DismissFloatingText -> dismissFloat(intent.id)
        is GameContract.Intent.DismissOnoma -> dismissOnoma(intent.id)
    }

    private fun loadGame() = viewModelScope.launch {
        val saved = repository.gameState.first()
        lastTick = currentTimeMs()
        _state.update { it.copy(gameState = saved, isLoading = false) }
    }

    private fun handleDunk() {
        val cur = _state.value.gameState
        val new = performDunk(cur)
        val gain = new.dataFame - cur.dataFame

        val effect = when {
            new.isCriticalHit -> BallEffect.CRITICAL
            Random.nextDouble() < 0.12 -> BallEffect.POWER
            else -> BallEffect.NORMAL
        }

        val floating = GameContract.FloatingTextData(
            id = floatingId++,
            text = if (new.isCriticalHit) "CRITICAL!! +$gain" else "+$gain",
            isCritical = new.isCriticalHit
        )
        val onom = GameContract.OnomaData(
            id = floatingId++,
            text = pickOnoma(effect),
            offsetX = Random.nextFloat() * 180f - 90f,
            offsetY = Random.nextFloat() * 60f - 120f,
            style = effect
        )

        viewModelScope.launch {
            delay(350L)
            _state.update { it.copy(ballEffect = BallEffect.NORMAL) }
        }
        _state.update {
            it.copy(
                gameState = new,
                floatingTexts = it.floatingTexts + floating,
                onomatopees = it.onomatopees + onom,
                ballEffect = effect
            )
        }
    }

    private fun pickOnoma(effect: BallEffect) = when (effect) {
        BallEffect.CRITICAL -> listOf("MAX DUNK!!", "HYPER!!", "CRITICAL!!", "ULTRA!!").random()
        BallEffect.POWER -> listOf("SMASH!!", "BANG!!", "CRASH!!", "SLAM!!").random()
        BallEffect.NORMAL -> listOf("DUNK!", "SWISH!", "ZAP!", "POW!", "BING!").random()
    }

    private fun handleBuyUpgrade(id: String) =
        _state.update { it.copy(gameState = purchaseUpgrade(it.gameState, id)) }

    private fun handlePrestige() =
        _state.update { it.copy(gameState = prestige(it.gameState), floatingTexts = emptyList(), onomatopees = emptyList()) }

    private fun dismissFloat(id: Long) =
        _state.update { it.copy(floatingTexts = it.floatingTexts.filterNot { f -> f.id == id }) }

    private fun dismissOnoma(id: Long) =
        _state.update { it.copy(onomatopees = it.onomatopees.filterNot { o -> o.id == id }) }

    private fun startAutoHacker() = viewModelScope.launch {
        while (isActive) {
            delay(100L)
            val now = currentTimeMs()
            val delta = now - lastTick
            lastTick = now
            if (!_state.value.isLoading)
                _state.update { it.copy(gameState = autoHacker(it.gameState, delta)) }
        }
    }

    private fun startAutoSave() = viewModelScope.launch {
        while (isActive) { delay(5_000L); repository.save(_state.value.gameState) }
    }
}

expect fun currentTimeMs(): Long
