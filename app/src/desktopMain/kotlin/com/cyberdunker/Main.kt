package com.cyberdunker

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.cyberdunker.core.theme.CyberDunkerTheme
import com.cyberdunker.di.commonModule
import com.cyberdunker.di.desktopModule
import com.cyberdunker.ui.screens.GameScreen
import org.koin.core.context.startKoin

fun main() {
    startKoin {
        modules(commonModule, desktopModule)
    }
    application {
        val state = rememberWindowState(size = DpSize(420.dp, 820.dp))
        Window(
            onCloseRequest = ::exitApplication,
            title = "Cyber Dunker: Glitch Protocol",
            state = state,
            resizable = true
        ) {
            CyberDunkerTheme {
                GameScreen()
            }
        }
    }
}
