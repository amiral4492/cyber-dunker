package com.cyberdunker.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.sp
import com.cyberdunker.core.theme.*
import com.cyberdunker.viewmodel.GameContract
import kotlin.math.roundToInt

@Composable
fun OnomaText(data: GameContract.OnomaData, onEnd: () -> Unit) {
    var started by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (started) 1.15f else 0.25f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "onom_scale"
    )
    val alpha by animateFloatAsState(
        targetValue = if (started) 0f else 1f,
        animationSpec = tween(durationMillis = 850, delayMillis = 180),
        finishedListener = { onEnd() },
        label = "onom_alpha"
    )
    val floatY by animateFloatAsState(
        targetValue = if (started) -55f else 0f,
        animationSpec = tween(850),
        label = "onom_y"
    )

    LaunchedEffect(data.id) { started = true }

    val color = when (data.style) {
        GameContract.BallEffect.CRITICAL -> DataGold
        GameContract.BallEffect.POWER -> CriticalRed
        GameContract.BallEffect.NORMAL -> NeonCyan
    }
    val size = when (data.style) {
        GameContract.BallEffect.CRITICAL -> 22.sp
        GameContract.BallEffect.POWER -> 20.sp
        GameContract.BallEffect.NORMAL -> 16.sp
    }

    Text(
        text = data.text,
        modifier = Modifier
            .offset { IntOffset(data.offsetX.roundToInt(), (data.offsetY + floatY).roundToInt()) }
            .scale(scale)
            .alpha(alpha),
        fontSize = size,
        fontWeight = FontWeight.Black,
        color = color
    )
}
