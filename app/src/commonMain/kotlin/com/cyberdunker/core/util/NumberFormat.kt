package com.cyberdunker.core.util

fun Long.formatDataFame(): String = when {
    this >= 1_000_000_000_000L -> String.format("%.2fT", this / 1_000_000_000_000.0)
    this >= 1_000_000_000L -> String.format("%.2fG", this / 1_000_000_000.0)
    this >= 1_000_000L -> String.format("%.2fM", this / 1_000_000.0)
    this >= 1_000L -> String.format("%.1fK", this / 1_000.0)
    else -> this.toString()
}

fun Long.formatPerSecond(): String = "${this.formatDataFame()}/s"
