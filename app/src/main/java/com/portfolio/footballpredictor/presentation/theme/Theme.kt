package com.portfolio.footballpredictor.presentation.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush

private val FootballDarkColorScheme = darkColorScheme(
    primary = AccentBlue,
    onPrimary = TextPrimary,
    secondary = ProbAwayBar,
    onSecondary = TextPrimary,
    tertiary = ProbHomeBar,
    onTertiary = TextPrimary,
    background = BgNavyBottom,
    onBackground = TextPrimary,
    surface = GlassCardSurface,
    onSurface = TextPrimary,
    surfaceVariant = MatchCardSurface,
    onSurfaceVariant = TextSecondary,
    outline = GlassCardBorder
)

/**
 * Tema utama aplikasi Football Predictor.
 * Selalu menggunakan skema gelap dark navy (dynamicColor dinonaktifkan).
 */
@Composable
fun FootballPredictorTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = FootballDarkColorScheme,
        typography = AppTypography,
        content = content
    )
}

/**
 * Kontainer latar belakang gradasi radial dark navy sesuai desain Figma.
 */
@Composable
fun NavyGradientBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(BgCanvasBase)
            .drawBehind {
                val center = Offset(x = size.width * 0.5f, y = -size.height * 0.08f)
                val radius = size.maxDimension * 0.95f
                drawRect(
                    brush = Brush.radialGradient(
                        colorStops = arrayOf(
                            0.0f to BgNavyTopGlow,
                            0.26f to BgNavyMidUpper,
                            0.40f to BgNavyMid,
                            0.55f to BgNavyLower,
                            1.0f to BgNavyBottom
                        ),
                        center = center,
                        radius = radius
                    )
                )
            },
        content = content
    )
}
