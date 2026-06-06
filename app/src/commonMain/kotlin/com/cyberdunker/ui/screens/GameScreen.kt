package com.cyberdunker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cyberdunker.ui.components.*
import com.cyberdunker.viewmodel.GameContract
import com.cyberdunker.viewmodel.GameViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun GameScreen(viewModel: GameViewModel = koinViewModel()) {
    val state by viewModel.state.collectAsState()

    if (state.isLoading) {
        CyberBackground {
            Box(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding(), Alignment.Center) {
                GlitchText("LOADING...")
            }
        }
        return
    }

    CyberBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(6.dp))
            ScoreBoard(state.gameState, modifier = Modifier.padding(bottom = 4.dp))

            Box(
                modifier = Modifier.weight(0.42f).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                DunkBall(
                    onClick = { viewModel.onIntent(GameContract.Intent.Dunk) },
                    ballEffect = state.ballEffect
                )
                state.floatingTexts.forEach { ft ->
                    FloatingText(ft, onAnimationEnd = {
                        viewModel.onIntent(GameContract.Intent.DismissFloatingText(ft.id))
                    })
                }
                state.onomatopees.forEach { onom ->
                    OnomaText(onom, onEnd = {
                        viewModel.onIntent(GameContract.Intent.DismissOnoma(onom.id))
                    })
                }
            }

            PrestigeButton(
                state = state.gameState,
                onPrestige = { viewModel.onIntent(GameContract.Intent.Prestige) },
                modifier = Modifier.padding(vertical = 6.dp)
            )
            UpgradeList(
                state = state.gameState,
                onBuyUpgrade = { viewModel.onIntent(GameContract.Intent.BuyUpgrade(it)) },
                modifier = Modifier.weight(0.58f)
            )
        }
    }
}
