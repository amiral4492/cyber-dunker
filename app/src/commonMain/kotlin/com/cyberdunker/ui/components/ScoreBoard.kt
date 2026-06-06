package com.cyberdunker.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberdunker.core.theme.*
import com.cyberdunker.core.util.formatDataFame
import com.cyberdunker.core.util.formatPerSecond
import com.cyberdunker.domain.models.GameState

@Composable
fun ScoreBoard(state: GameState, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth()
            .border(1.dp, NeonCyan.copy(alpha = 0.4f), RoundedCornerShape(8.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "DATA-FAME", fontSize = 11.sp, letterSpacing = 4.sp, color = TextSecondary, fontWeight = FontWeight.Medium)
        GlitchText(
            text = state.dataFame.formatDataFame(),
            style = TextStyle(fontSize = 42.sp, fontWeight = FontWeight.Black, color = NeonCyan)
        )
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            StatChip("PAR CLIC", state.effectiveClickPower.formatDataFame())
            StatChip("AUTO", state.dataFamePerSecond.formatPerSecond())
            if (state.prestigeLevel > 0) StatChip("PRESTIGE", "x${String.format("%.1f", state.prestigeMultiplier)}")
        }
    }
}

@Composable
private fun StatChip(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, fontSize = 9.sp, color = TextSecondary, letterSpacing = 2.sp)
        Text(text = value, fontSize = 14.sp, color = NeonMagenta, fontWeight = FontWeight.Bold)
    }
}
