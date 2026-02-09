package com.example.firstmobilelab.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import com.example.firstmobilelab.R

private val AppTypography = Typography()

@Composable
fun FirstMobileLabTheme(content: @Composable () -> Unit) {
    val scheme = lightColorScheme(
        primary = colorResource(R.color.accent_text),
        secondary = colorResource(R.color.accent_text),
        background = colorResource(R.color.card_background),
        surface = colorResource(R.color.card_background),
        onBackground = colorResource(R.color.primary_text),
        onSurface = colorResource(R.color.primary_text)
    )

    MaterialTheme(
        colorScheme = scheme,
        typography = AppTypography,
        content = content
    )
}