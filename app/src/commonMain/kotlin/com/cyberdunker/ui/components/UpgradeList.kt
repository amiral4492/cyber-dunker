package com.cyberdunker.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberdunker.core.theme.NeonCyan
import com.cyberdunker.core.theme.TextSecondary
import com.cyberdunker.domain.models.GameState
import com.cyberdunker.domain.models.UpgradeType

@Composable
fun UpgradeList(state: GameState, onBuyUpgrade: (String) -> Unit, modifier: Modifier = Modifier) {
    val clickUpgrades = state.upgrades.filter { it.type == UpgradeType.CLICK }
    val autoUpgrades = state.upgrades.filter { it.type == UpgradeType.AUTO }
    LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(5.dp), contentPadding = PaddingValues(bottom = 16.dp)) {
        item { Text("AMÉLIORATIONS", fontSize = 11.sp, letterSpacing = 3.sp, color = NeonCyan, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 6.dp)) }
        if (clickUpgrades.isNotEmpty()) {
            item { SectionHeader("[ CLICK POWER ]") }
            items(clickUpgrades, key = { it.id }) { UpgradeItem(it, state.dataFame) { onBuyUpgrade(it.id) } }
        }
        if (autoUpgrades.isNotEmpty()) {
            item { SectionHeader("[ AUTO-HACKERS ]") }
            items(autoUpgrades, key = { it.id }) { UpgradeItem(it, state.dataFame) { onBuyUpgrade(it.id) } }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(title, fontSize = 10.sp, letterSpacing = 2.sp, color = TextSecondary, modifier = Modifier.padding(top = 8.dp, bottom = 2.dp))
}
