package com.portfolio.footballpredictor.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.portfolio.footballpredictor.presentation.theme.GlassCardBorder
import com.portfolio.footballpredictor.presentation.theme.GlassCardSurface

/**
 * Kartu transparan bergaya glassmorphism dengan border tipis sesuai token Figma.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    containerColor: Color = GlassCardSurface,
    backgroundBrush: Brush? = null,
    borderColor: Color = GlassCardBorder,
    cornerRadius: Dp = 16.dp,
    contentPadding: PaddingValues = PaddingValues(17.dp),
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val baseModifier = modifier
        .clip(shape)
        .then(
            if (backgroundBrush != null) {
                Modifier.background(brush = backgroundBrush, shape = shape)
            } else {
                Modifier.background(color = containerColor, shape = shape)
            }
        )
        .border(width = 1.dp, color = borderColor, shape = shape)
        .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
        .padding(contentPadding)

    Box(modifier = baseModifier, content = content)
}
