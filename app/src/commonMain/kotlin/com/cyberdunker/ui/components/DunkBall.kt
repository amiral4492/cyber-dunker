package com.cyberdunker.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberdunker.core.theme.*
import com.cyberdunker.viewmodel.GameContract

@Composable
fun DunkBall(
    onClick: () -> Unit,
    ballEffect: GameContract.BallEffect = GameContract.BallEffect.NORMAL,
    modifier: Modifier = Modifier
) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.87f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh),
        label = "scale",
        finishedListener = { isPressed = false }
    )

    val primaryColor by animateColorAsState(
        targetValue = when (ballEffect) {
            GameContract.BallEffect.CRITICAL -> DataGold
            GameContract.BallEffect.POWER -> CriticalRed
            GameContract.BallEffect.NORMAL -> NeonCyan
        },
        animationSpec = tween(180), label = "ball_primary"
    )
    val ringGlow by animateColorAsState(
        targetValue = when (ballEffect) {
            GameContract.BallEffect.CRITICAL -> DataGold.copy(alpha = 0.55f)
            GameContract.BallEffect.POWER -> CriticalRed.copy(alpha = 0.45f)
            GameContract.BallEffect.NORMAL -> NeonCyan.copy(alpha = 0.25f)
        },
        animationSpec = tween(180), label = "ball_ring"
    )

    Box(modifier = modifier.size(220.dp), contentAlignment = Alignment.Center) {
        // Outer glow ring
        Box(
            modifier = Modifier.size(215.dp).scale(scale * 1.02f).clip(CircleShape)
                .background(Brush.radialGradient(listOf(NeonCyan.copy(alpha = 0f), NeonCyan.copy(alpha = 0f), ringGlow)))
        )
        // Ball body
        Box(
            modifier = Modifier.size(200.dp).scale(scale).clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colorStops = arrayOf(
                            0.0f to primaryColor.copy(alpha = 0.85f),
                            0.5f to NeonMagenta.copy(alpha = 0.6f),
                            1.0f to DeepBlack
                        )
                    )
                )
                .pointerInput(Unit) {
                    detectTapGestures(
                        onPress = { isPressed = true; tryAwaitRelease(); isPressed = false },
                        onTap = { onClick() }
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Text(text = "🏀", fontSize = 78.sp)
        }
    }
}
