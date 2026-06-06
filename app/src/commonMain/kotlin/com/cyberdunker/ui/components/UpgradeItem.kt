package com.cyberdunker.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberdunker.core.theme.*
import com.cyberdunker.core.util.formatDataFame
import com.cyberdunker.domain.models.Upgrade
import com.cyberdunker.domain.models.UpgradeType

@Composable
fun UpgradeItem(upgrade: Upgrade, currentDataFame: Long, onBuy: () -> Unit) {
    val canAfford = currentDataFame >= upgrade.currentCost
    val icon = if (upgrade.type == UpgradeType.CLICK) "👟" else "🤖"
    Row(
        modifier = Modifier.fillMaxWidth()
            .clip(RoundedCornerShape(6.dp))
            .background(if (canAfford) NeonMagenta.copy(alpha = 0.04f) else SurfaceCard)
            .border(1.dp, if (canAfford) NeonMagenta.copy(alpha = 0.6f) else SurfaceBorder, RoundedCornerShape(6.dp))
            .clickable(enabled = canAfford) { onBuy() }
            .padding(horizontal = 12.dp, vertical = 10.dp)
            .alpha(if (canAfford) 1f else 0.45f),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = icon, fontSize = 26.sp, modifier = Modifier.padding(end = 10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(upgrade.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                if (upgrade.level > 0) { Spacer(Modifier.width(6.dp)); Text("Lv.${upgrade.level}", fontSize = 11.sp, color = NeonCyan, fontWeight = FontWeight.Bold) }
            }
            Text(upgrade.description, fontSize = 11.sp, color = TextSecondary)
        }
        Text(upgrade.currentCost.formatDataFame(), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = if (canAfford) DataGold else TextDisabled)
    }
}
