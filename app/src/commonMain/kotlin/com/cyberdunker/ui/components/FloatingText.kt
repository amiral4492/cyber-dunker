package com.cyberdunker.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.sp
import com.cyberdunker.core.theme.CriticalRed
import com.cyberdunker.core.theme.DataGold
import com.cyberdunker.viewmodel.GameContract

@Composable
fun FloatingText(data: GameContract.FloatingTextData, onAnimationEnd: () -> Unit) {
    var started by remember { mutableStateOf(false) }
    val offsetY by animateFloatAsState(
        targetValue = if (started) -180f else 0f,
        animationSpec = tween(1200, easing = FastOutLinearInEasing),
        label = "float_y"
    )
    val alpha by animateFloatAsState(
        targetValue = if (started) 0f else 1f,
        animationSpec = tween(1200),
        finishedListener = { onAnimationEnd() },
        label = "float_a"
    )
    LaunchedEffect(data.id) { started = true }
    Text(
        text = data.text,
        modifier = Modifier.offset { IntOffset(0, offsetY.toInt()) }.alpha(alpha),
        fontSize = if (data.isCritical) 26.sp else 18.sp,
        fontWeight = FontWeight.Black,
        color = if (data.isCritical) CriticalRed else DataGold
    )
}
