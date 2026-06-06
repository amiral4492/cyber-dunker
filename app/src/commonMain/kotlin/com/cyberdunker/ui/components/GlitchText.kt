package com.cyberdunker.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.sp
import com.cyberdunker.core.theme.NeonCyan
import com.cyberdunker.core.theme.NeonMagenta

@Composable
fun GlitchText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = TextStyle(fontSize = 28.sp, fontWeight = FontWeight.Black, color = NeonCyan)
) {
    val transition = rememberInfiniteTransition(label = "glitch")
    val gx by transition.animateFloat(
        initialValue = 0f, targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = keyframes { durationMillis = 4000; 0f at 0; 3f at 80; -3f at 160; 1f at 240; 0f at 320 },
            repeatMode = RepeatMode.Restart
        ), label = "gx"
    )
    val ga by transition.animateFloat(
        initialValue = 0.3f, targetValue = 0.5f,
        animationSpec = infiniteRepeatable(tween(2000), RepeatMode.Reverse),
        label = "ga"
    )
    Box(modifier = modifier) {
        Text(text = text, modifier = Modifier.offset { IntOffset((gx - 3).toInt(), 2) }.alpha(ga), style = style.copy(color = NeonMagenta))
        Text(text = text, modifier = Modifier.offset { IntOffset(gx.toInt(), 0) }, style = style)
    }
}
