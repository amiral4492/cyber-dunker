package com.cyberdunker.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberdunker.core.theme.*
import com.cyberdunker.core.util.formatDataFame
import com.cyberdunker.domain.models.GameState

@Composable
fun PrestigeButton(state: GameState, onPrestige: () -> Unit, modifier: Modifier = Modifier) {
    val available = state.canPrestige
    val pulse = rememberInfiniteTransition(label = "pulse")
    val ba by pulse.animateFloat(initialValue = 0.6f, targetValue = 1f, animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse), label = "ba")
    Box(
        modifier = modifier.fillMaxWidth()
            .border(if (available) 2.dp else 1.dp, if (available) DataGold.copy(alpha = ba) else SurfaceBorder, RoundedCornerShape(8.dp))
            .clickable(enabled = available) { onPrestige() }
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .alpha(if (available) 1f else 0.35f),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("⚡ SYSTEM REBOOT ⚡", fontSize = 15.sp, fontWeight = FontWeight.Black, color = if (available) DataGold else TextSecondary, letterSpacing = 2.sp)
            Text(
                if (available) "Reset → multiplicateur x${String.format("%.1f", 1.0 + (state.prestigeLevel + 1) * 0.5)} permanent"
                else "Requis : ${GameState.PRESTIGE_THRESHOLD.formatDataFame()} DF total (${state.totalDataFame.formatDataFame()} accumulés)",
                fontSize = 10.sp, color = TextSecondary, textAlign = TextAlign.Center
            )
        }
    }
}
