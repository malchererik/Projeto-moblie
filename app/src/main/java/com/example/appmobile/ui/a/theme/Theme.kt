package com.example.appmobile.ui.a.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

@Composable
fun APPMobileTheme(
    content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Ciano,
            secondary = Laranja,
            background = Branco
        ),
        typography = AppTypography,
        content = content
    )
}