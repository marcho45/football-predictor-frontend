package com.portfolio.footballpredictor.presentation.theme

import androidx.compose.ui.graphics.Color

// Latar belakang radial navy (diekstrak dari frame Figma 34:620 & 36:1281)
val BgCanvasBase = Color(0xFF050811)
val BgNavyTopGlow = Color(0xFF1E3A8A)
val BgNavyMidUpper = Color(0xFF152654)
val BgNavyMid = Color(0xFF111C39)
val BgNavyLower = Color(0xFF0C121E)
val BgNavyBottom = Color(0xFF080C16)
val BgMatchesBottom = Color(0xFF0A0D14)

// Permukaan & border efek glassmorphism
val GlassCardSurface = Color(0xBF131B2E) // rgba(19, 27, 46, 0.75)
val GlassCardBorder = Color(0x14FFFFFF) // rgba(255, 255, 255, 0.08)
val MatchCardSurface = Color(0xE6131720) // rgba(19, 23, 32, 0.90)
val MatchCardBorder = Color(0x0DFFFFFF) // rgba(255, 255, 255, 0.05)
val GlassPillSurface = Color(0x0DFFFFFF) // rgba(255, 255, 255, 0.05)
val GlassBorderStrong = Color(0x1AFFFFFF) // rgba(255, 255, 255, 0.10)
val NavBarSurface = Color(0xF2161B24) // rgba(22, 27, 36, 0.95)
val DayCellInactiveSurface = Color(0xFF151A24)
val FilterChipInactiveSurface = Color(0xFF181D27)
val SegmentedContainerSurface = Color(0xE6121724)
val BackButtonSurface = Color(0xCC1B2230)
val BadgeCircleSurface = Color(0xCC171D2B)
val NotificationButtonSurface = Color(0x14FFFFFF)
val TrackBackground = Color(0xFF141B2B)

// Gradien kartu Match of the Day
val MotdGradientStart = Color(0xFF450A0A)
val MotdGradientMid = Color(0xFF171C26)
val MotdGradientEnd = Color(0xFF0E1E38)
val MotdPillFill = Color(0xE68B181B)
val MotdPillBorder = Color(0x4DEF4444)

// Warna aksen & semantik
val AccentBlue = Color(0xFF195DE6)
val AccentBlueBorder = Color(0x6660A5FA)
val AccentBlueLight = Color(0xFFDBEAFE)
val ProbHomeBar = Color(0xFFDC2626)
val ProbHomeText = Color(0xFFEF4444)
val ProbDrawBar = Color(0xFF475569)
val ProbAwayBar = Color(0xFF2563EB)
val ProbAwayText = Color(0xFF3B82F6)
val AttackValueText = Color(0xFFF87171)
val DefenseValueText = Color(0xFF60A5FA)
val PillRedPrimary = Color(0xFFC51D24)
val PillRedSecondary = Color(0xFFB91C1C)
val PillNeutralSlate = Color(0xFF4B5563)
val PillFinishedSurface = Color(0xFF29303D)
val UnreadDotRed = Color(0xFFE5484D)
val UnreadDotRing = Color(0xFF0C0E14)
val ScoreGlowBlue = Color(0x592563EB)

// Warna teks
val TextPrimary = Color(0xFFFFFFFF)
val TextPrimary90 = Color(0xE6FFFFFF)
val TextPrimary80 = Color(0xCCFFFFFF)
val TextSecondary = Color(0xFF94A3B8)
val TextMuted = Color(0xFF9CA3AF)
val TextChipInactive = Color(0xFFD1D5DB)
val TextSubtitleLight = Color(0xFFE5E7EB)

/** Mengembalikan warna aksen monogram klub untuk TeamBadge sementara sebelum aset logo dipakai. */
fun teamAccentColor(shortName: String): Color = when (shortName.uppercase()) {
    "ARS" -> Color(0xFFEF0107)
    "CHE" -> Color(0xFF034694)
    "LIV" -> Color(0xFFC8102E)
    "MCI" -> Color(0xFF6CABDD)
    "MUN" -> Color(0xFFDA291C)
    "TOT" -> Color(0xFF132257)
    "NEW" -> Color(0xFF241F20)
    "NFO" -> Color(0xFFDD0000)
    "WHU" -> Color(0xFF7A2038)
    else -> AccentBlue
}
