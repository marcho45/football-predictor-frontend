package com.portfolio.footballpredictor.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.portfolio.footballpredictor.presentation.theme.MatchCardBorder
import com.portfolio.footballpredictor.presentation.theme.ProbAwayBar
import com.portfolio.footballpredictor.presentation.theme.ProbDrawBar
import com.portfolio.footballpredictor.presentation.theme.ProbHomeBar
import com.portfolio.footballpredictor.presentation.theme.TrackBackground

/**
 * Bar horizontal 3 segmen untuk menampilkan proporsi peluang Home / Draw / Away.
 */
@Composable
fun WinProbabilityBar(
    homeWinPct: Int,
    drawPct: Int,
    awayWinPct: Int,
    modifier: Modifier = Modifier
) {
    val homeWeight = homeWinPct.coerceAtLeast(1).toFloat()
    val drawWeight = drawPct.coerceAtLeast(1).toFloat()
    val awayWeight = awayWinPct.coerceAtLeast(1).toFloat()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(12.dp)
            .clip(CircleShape)
            .background(TrackBackground)
            .border(width = 1.dp, color = MatchCardBorder, shape = CircleShape)
            .padding(3.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .weight(homeWeight)
                .fillMaxHeight()
                .clip(RoundedCornerShape(topStart = 999.dp, bottomStart = 999.dp))
                .background(ProbHomeBar)
        )
        Box(
            modifier = Modifier
                .weight(drawWeight)
                .fillMaxHeight()
                .background(ProbDrawBar)
        )
        Box(
            modifier = Modifier
                .weight(awayWeight)
                .fillMaxHeight()
                .clip(RoundedCornerShape(topEnd = 999.dp, bottomEnd = 999.dp))
                .background(ProbAwayBar)
        )
    }
}
