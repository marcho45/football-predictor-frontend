package com.portfolio.footballpredictor.presentation.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.portfolio.footballpredictor.R
import com.portfolio.footballpredictor.presentation.theme.BadgeCircleSurface
import com.portfolio.footballpredictor.presentation.theme.GlassBorderStrong
import com.portfolio.footballpredictor.presentation.theme.TextPrimary
import com.portfolio.footballpredictor.presentation.theme.teamAccentColor

/** Ukuran standar badge klub mengacu pada komponen TeamBadge di Figma. */
enum class TeamBadgeSize(
    val containerDp: Dp,
    val innerDp: Dp,
    val fontSize: TextUnit
) {
    ExtraSmall(containerDp = 20.dp, innerDp = 20.dp, fontSize = 8.sp),
    Small(containerDp = 36.dp, innerDp = 36.dp, fontSize = 11.sp),
    Medium(containerDp = 64.dp, innerDp = 64.dp, fontSize = 16.sp),
    Large(containerDp = 80.dp, innerDp = 56.dp, fontSize = 15.sp)
}

/**
 * Menampilkan logo resmi klub dari res/drawable berdasarkan shortName,
 * atau jatuh kembali ke monogram warna bila aset klub belum tersedia.
 */
@Composable
fun TeamBadge(
    shortName: String,
    size: TeamBadgeSize,
    modifier: Modifier = Modifier
) {
    val logoRes = teamBadgeDrawableRes(shortName)

    if (size == TeamBadgeSize.Large) {
        Box(
            modifier = modifier
                .size(size.containerDp)
                .clip(CircleShape)
                .background(BadgeCircleSurface)
                .border(width = 1.dp, color = GlassBorderStrong, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            BadgeContent(
                shortName = shortName,
                logoRes = logoRes,
                diameter = size.innerDp,
                fontSize = size.fontSize
            )
        }
    } else {
        BadgeContent(
            shortName = shortName,
            logoRes = logoRes,
            diameter = size.containerDp,
            fontSize = size.fontSize,
            modifier = modifier
        )
    }
}

@Composable
private fun BadgeContent(
    shortName: String,
    @DrawableRes logoRes: Int?,
    diameter: Dp,
    fontSize: TextUnit,
    modifier: Modifier = Modifier
) {
    if (logoRes != null) {
        Image(
            painter = painterResource(id = logoRes),
            contentDescription = shortName,
            contentScale = ContentScale.Fit,
            modifier = modifier.size(diameter)
        )
    } else {
        val accent = teamAccentColor(shortName)
        val badgeBrush = Brush.verticalGradient(
            colors = listOf(accent, accent.copy(alpha = 0.72f))
        )
        Box(
            modifier = modifier
                .size(diameter)
                .clip(CircleShape)
                .background(brush = badgeBrush)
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
}

@DrawableRes
private fun teamBadgeDrawableRes(shortName: String): Int? = when (shortName.uppercase()) {
    "ARS" -> R.drawable.badge_ars
    "AVL" -> R.drawable.badge_avl
    "BHA" -> R.drawable.badge_bha
    "BOU" -> R.drawable.badge_bou
    "BRE" -> R.drawable.badge_bre
    "CHE" -> R.drawable.badge_che
    "COV" -> R.drawable.badge_cov
    "CRY" -> R.drawable.badge_cry
    "EVE" -> R.drawable.badge_eve
    "FUL" -> R.drawable.badge_ful
    "HUL" -> R.drawable.badge_hul
    "IPS" -> R.drawable.badge_ips
    "LEE" -> R.drawable.badge_lee
    "LIV" -> R.drawable.badge_liv
    "MCI" -> R.drawable.badge_mci
    "MUN" -> R.drawable.badge_mun
    "NEW" -> R.drawable.badge_new
    "NFO" -> R.drawable.badge_nfo
    "SUN" -> R.drawable.badge_sun
    "TOT" -> R.drawable.badge_tot
    else -> null
}
