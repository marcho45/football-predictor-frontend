package com.portfolio.footballpredictor.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.portfolio.footballpredictor.presentation.theme.BadgeCircleSurface
import com.portfolio.footballpredictor.presentation.theme.GlassBorderStrong
import com.portfolio.footballpredictor.presentation.theme.TextPrimary
import com.portfolio.footballpredictor.presentation.theme.teamAccentColor

/**
 * Ukuran standar badge klub mengacu pada komponen TeamBadge di Figma.
 */
enum class TeamBadgeSize(
    val containerDp: Dp,
    val innerDp: Dp,
    val fontSize: TextUnit
) {
    Small(containerDp = 36.dp, innerDp = 36.dp, fontSize = 11.sp),
    Medium(containerDp = 64.dp, innerDp = 64.dp, fontSize = 16.sp),
    Large(containerDp = 80.dp, innerDp = 56.dp, fontSize = 15.sp)
}

/**
 * Menampilkan lencana singkatan klub (monogram) dengan warna aksen masing-masing tim.
 * Terisolasi di satu composable agar mudah diganti aset logo klub pada tahap berikutnya.
 */
@Composable
fun TeamBadge(
    shortName: String,
    size: TeamBadgeSize,
    modifier: Modifier = Modifier
) {
    val accent = teamAccentColor(shortName)
    val badgeBrush = Brush.verticalGradient(
        colors = listOf(accent, accent.copy(alpha = 0.72f))
    )

    if (size == TeamBadgeSize.Large) {
        Box(
            modifier = modifier
                .size(size.containerDp)
                .clip(CircleShape)
                .background(BadgeCircleSurface)
                .border(width = 1.dp, color = GlassBorderStrong, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            MonogramCircle(
                shortName = shortName,
                diameter = size.innerDp,
                fontSize = size.fontSize,
                brush = badgeBrush
            )
        }
    } else {
        MonogramCircle(
            shortName = shortName,
            diameter = size.containerDp,
            fontSize = size.fontSize,
            brush = badgeBrush,
            modifier = modifier
        )
    }
}

@Composable
private fun MonogramCircle(
    shortName: String,
    diameter: Dp,
    fontSize: TextUnit,
    brush: Brush,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(diameter)
            .clip(CircleShape)
            .background(brush = brush)
            .border(width = 1.dp, color = Color.White.copy(alpha = 0.22f), shape = CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = shortName.uppercase(),
            color = TextPrimary,
            fontSize = fontSize,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.4.sp
        )
    }
}
