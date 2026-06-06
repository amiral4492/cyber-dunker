package com.cyberdunker.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.cyberdunker.core.theme.DeepBlack
import com.cyberdunker.core.theme.NeonCyan

@Composable
fun CyberBackground(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Box(modifier = modifier.fillMaxSize().background(DeepBlack)) {
        Canvas(modifier = Modifier.fillMaxSize()) { drawCyberGrid() }
        content()
    }
}

private fun DrawScope.drawCyberGrid() {
    val step = 60f
    val line = NeonCyan.copy(alpha = 0.04f)
    var x = 0f
    while (x < size.width) {
        drawLine(line, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
        x += step
    }
    var y = 0f
    while (y < size.height) {
        drawLine(line, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
        y += step
    }
    drawLine(NeonCyan.copy(alpha = 0.08f), Offset(size.width / 2, 0f), Offset(size.width / 2, size.height), strokeWidth = 1f)
    drawLine(NeonCyan.copy(alpha = 0.08f), Offset(0f, size.height / 2), Offset(size.width, size.height / 2), strokeWidth = 1f)
}
