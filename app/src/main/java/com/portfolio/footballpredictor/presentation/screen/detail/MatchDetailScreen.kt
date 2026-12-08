package com.portfolio.footballpredictor.presentation.screen.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.portfolio.footballpredictor.R
import com.portfolio.footballpredictor.domain.model.FakeMatchData
import com.portfolio.footballpredictor.domain.model.Match
import com.portfolio.footballpredictor.domain.model.MatchPredictionInfo
import com.portfolio.footballpredictor.domain.model.MatchResult
import com.portfolio.footballpredictor.domain.model.MatchVenue
import com.portfolio.footballpredictor.domain.model.RecentMatchItem
import com.portfolio.footballpredictor.presentation.components.BottomNavBar
import com.portfolio.footballpredictor.presentation.components.BottomNavTab
import com.portfolio.footballpredictor.presentation.components.GlassCard
import com.portfolio.footballpredictor.presentation.components.TeamBadge
import com.portfolio.footballpredictor.presentation.components.TeamBadgeSize
import com.portfolio.footballpredictor.presentation.components.WinProbabilityBar
import com.portfolio.footballpredictor.presentation.theme.AccentBlue
import com.portfolio.footballpredictor.presentation.theme.AttackValueText
import com.portfolio.footballpredictor.presentation.theme.BackButtonSurface
import com.portfolio.footballpredictor.presentation.theme.DefenseValueText
import com.portfolio.footballpredictor.presentation.theme.FootballPredictorTheme
import com.portfolio.footballpredictor.presentation.theme.FormAvatarBg
import com.portfolio.footballpredictor.presentation.theme.FormCardDivider
import com.portfolio.footballpredictor.presentation.theme.FormOpponentText
import com.portfolio.footballpredictor.presentation.theme.FormWinGreen
import com.portfolio.footballpredictor.presentation.theme.GlassBorderStrong
import com.portfolio.footballpredictor.presentation.theme.GlassPillSurface
import com.portfolio.footballpredictor.presentation.theme.MatchCardBorder
import com.portfolio.footballpredictor.presentation.theme.NavyGradientBackground
import com.portfolio.footballpredictor.presentation.theme.ProbAwayBar
import com.portfolio.footballpredictor.presentation.theme.ProbAwayText
import com.portfolio.footballpredictor.presentation.theme.ProbDrawBar
import com.portfolio.footballpredictor.presentation.theme.ProbHomeBar
import com.portfolio.footballpredictor.presentation.theme.ProbHomeText
import com.portfolio.footballpredictor.presentation.theme.SegmentedContainerSurface
import com.portfolio.footballpredictor.presentation.theme.TextPrimary
import com.portfolio.footballpredictor.presentation.theme.TextPrimary80
import com.portfolio.footballpredictor.presentation.theme.TextPrimary90
import com.portfolio.footballpredictor.presentation.theme.TextSecondary
import com.portfolio.footballpredictor.presentation.theme.TrackBackground

/**
 * Route layar detail pertandingan yang terhubung dengan MatchDetailViewModel.
 */
@Composable
fun MatchDetailRoute(
    onBackClick: () -> Unit,
    onNavigateToMatches: () -> Unit,
    onNavigateToTable: () -> Unit,
    viewModel: MatchDetailViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    MatchDetailScreen(
        uiState = uiState,
        onBackClick = onBackClick,
        onSelectTab = viewModel::onSelectTab,
        onNavigateToMatches = onNavigateToMatches,
        onNavigateToTable = onNavigateToTable
    )
}

/**
 * Tampilan layar detail pertandingan (Tab Prediction aktif, Tab Form placeholder rapi).
 */
@Composable
fun MatchDetailScreen(
    uiState: MatchDetailUiState,
    onBackClick: () -> Unit,
    onSelectTab: (DetailTab) -> Unit,
    onNavigateToMatches: () -> Unit,
    onNavigateToTable: () -> Unit,
    modifier: Modifier = Modifier
) {
    val match = uiState.match

    NavyGradientBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            DetailTopBar(
                matchweek = match?.matchweek ?: 11,
                onBackClick = onBackClick
            )

            if (match == null) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = stringResource(R.string.match_not_found),
                            style = MaterialTheme.typography.titleSmall,
                            color = TextSecondary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(start = 24.dp, end = 24.dp, bottom = 132.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    MatchIdentityHeader(match = match)

                    DetailTabSwitcher(
                        selectedTab = uiState.selectedTab,
                        onSelectTab = onSelectTab
                    )

                    when (uiState.selectedTab) {
                        DetailTab.PREDICTION -> {
                            WinProbabilityCard(prediction = match.prediction)
                            TeamStrengthCard(prediction = match.prediction)
                            MostLikelyScoreCard(prediction = match.prediction)
                        }
                        DetailTab.FORM -> {
                            TeamLastFiveCard(
                                teamName = match.home.name,
                                recentMatches = match.homeLast5
                            )
                            TeamLastFiveCard(
                                teamName = match.away.name,
                                recentMatches = match.awayLast5
                            )
                        }
                    }
                }
            }
        }

        BottomNavBar(
            selectedTab = BottomNavTab.MATCHES,
            onSelectTab = { tab ->
                when (tab) {
                    BottomNavTab.MATCHES -> onNavigateToMatches()
                    BottomNavTab.TABLE -> onNavigateToTable()
                }
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        )
    }
}

@Composable
private fun DetailTopBar(
    matchweek: Int,
    onBackClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(40.dp)
                .clip(CircleShape)
                .background(BackButtonSurface)
                .border(width = 1.dp, color = GlassBorderStrong, shape = CircleShape)
                .clickable(onClick = onBackClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                contentDescription = stringResource(R.string.cd_back),
                tint = TextPrimary,
                modifier = Modifier.size(22.dp)
            )
        }

        Text(
            text = stringResource(R.string.matchweek_title_format, matchweek),
            style = MaterialTheme.typography.titleLarge,
            color = TextPrimary,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
private fun MatchIdentityHeader(match: Match) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                TeamBadge(
                    shortName = match.home.shortName,
                    size = TeamBadgeSize.Large
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = match.home.shortName,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.7.sp,
                    color = TextPrimary
                )
            }

            Text(
                text = stringResource(R.string.vs_label),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp,
                color = TextSecondary,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                TeamBadge(
                    shortName = match.away.shortName,
                    size = TeamBadgeSize.Large
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = match.away.shortName,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.7.sp,
                    color = TextPrimary
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = stringResource(
                R.string.detail_kickoff_format,
                match.dateLabel,
                match.kickoffTimeLabel
            ),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Medium,
            letterSpacing = 0.3.sp,
            color = TextSecondary
        )
    }
}

@Composable
private fun DetailTabSwitcher(
    selectedTab: DetailTab,
    onSelectTab: (DetailTab) -> Unit
) {
    val containerShape = RoundedCornerShape(16.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(containerShape)
            .background(SegmentedContainerSurface)
            .border(width = 1.dp, color = MatchCardBorder, shape = containerShape)
            .padding(5.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        DetailTabButton(
            label = stringResource(R.string.tab_prediction),
            selected = selectedTab == DetailTab.PREDICTION,
            onClick = { onSelectTab(DetailTab.PREDICTION) },
            modifier = Modifier.weight(1f)
        )
        DetailTabButton(
            label = stringResource(R.string.tab_form),
            selected = selectedTab == DetailTab.FORM,
            onClick = { onSelectTab(DetailTab.FORM) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun DetailTabButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(12.dp)
    Box(
        modifier = modifier
            .clip(shape)
            .background(if (selected) AccentBlue else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
            color = if (selected) TextPrimary else TextSecondary
        )
    }
}

@Composable
private fun WinProbabilityCard(prediction: MatchPredictionInfo) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.win_probability_title),
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary90
            )

            WinProbabilityBar(
                homeWinPct = prediction.homeWinPct,
                drawPct = prediction.drawPct,
                awayWinPct = prediction.awayWinPct
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ProbabilityStatColumn(
                    valuePct = prediction.homeWinPct,
                    label = stringResource(R.string.label_home),
                    valueColor = ProbHomeText,
                    modifier = Modifier.weight(1f)
                )

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(34.dp)
                        .background(MatchCardBorder)
                )

                ProbabilityStatColumn(
                    valuePct = prediction.drawPct,
                    label = stringResource(R.string.label_draw),
                    valueColor = TextPrimary,
                    modifier = Modifier.weight(1f)
                )

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(34.dp)
                        .background(MatchCardBorder)
                )

                ProbabilityStatColumn(
                    valuePct = prediction.awayWinPct,
                    label = stringResource(R.string.label_away),
                    valueColor = ProbAwayText,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun ProbabilityStatColumn(
    valuePct: Int,
    label: String,
    valueColor: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.prob_pct_format, valuePct),
            style = MaterialTheme.typography.titleMedium,
            color = valueColor
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = TextSecondary
        )
    }
}

@Composable
private fun TeamStrengthCard(prediction: MatchPredictionInfo) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = stringResource(R.string.team_strength_title),
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary90
            )

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                StrengthMetricRow(
                    label = stringResource(R.string.label_attack),
                    value = prediction.attackStrength,
                    barBrush = Brush.horizontalGradient(listOf(ProbHomeBar, ProbHomeText)),
                    valueColor = AttackValueText
                )
                StrengthMetricRow(
                    label = stringResource(R.string.label_defense),
                    value = prediction.defenseStrength,
                    barBrush = Brush.horizontalGradient(listOf(ProbAwayBar, ProbAwayBar)),
                    valueColor = DefenseValueText
                )
            }
        }
    }
}

@Composable
private fun StrengthMetricRow(
    label: String,
    value: Int,
    barBrush: Brush,
    valueColor: Color
) {
    val progress = (value.coerceIn(0, 100)) / 100f
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Medium,
            color = TextPrimary80,
            modifier = Modifier.width(64.dp)
        )

        Box(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp)
                .height(8.dp)
                .clip(CircleShape)
                .background(TrackBackground)
                .border(width = 1.dp, color = MatchCardBorder, shape = CircleShape)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(barBrush)
            )
        }

        Text(
            text = value.toString(),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = valueColor,
            textAlign = TextAlign.End,
            modifier = Modifier.width(26.dp)
        )
    }
}

@Composable
private fun MostLikelyScoreCard(prediction: MatchPredictionInfo) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.most_likely_score_title),
                style = MaterialTheme.typography.titleSmall,
                color = TextPrimary90,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = prediction.mostLikelyScore,
                style = MaterialTheme.typography.displaySmall,
                letterSpacing = 1.8.sp,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                prediction.alternativeScores.forEach { scoreText ->
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(GlassPillSurface)
                            .border(width = 1.dp, color = GlassBorderStrong, shape = CircleShape)
                            .padding(horizontal = 21.dp, vertical = 7.dp)
                    ) {
                        Text(
                            text = scoreText,
                            style = MaterialTheme.typography.labelLarge,
                            letterSpacing = 0.3.sp,
                            color = TextPrimary90
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(thickness = 1.dp, color = MatchCardBorder)

            Spacer(modifier = Modifier.height(13.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = stringResource(R.string.cd_statistical_info),
                    tint = TextSecondary,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = stringResource(R.string.prediction_disclaimer),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Normal,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
private fun TeamLastFiveCard(
    teamName: String,
    recentMatches: List<RecentMatchItem>
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(17.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.last_five_title_format, teamName),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    recentMatches.forEach { item ->
                        ResultCircleBadge(
                            result = item.result,
                            diameter = 24.dp,
                            isSummary = true
                        )
                    }
                }
            }

            HorizontalDivider(thickness = 1.dp, color = FormCardDivider)

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                recentMatches.forEach { item ->
                    RecentMatchRow(item = item)
                }
            }
        }
    }
}

@Composable
private fun RecentMatchRow(item: RecentMatchItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(FormAvatarBg)
                    .border(width = 1.dp, color = GlassBorderStrong, shape = CircleShape)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                TeamBadge(
                    shortName = item.opponentShort,
                    size = TeamBadgeSize.ExtraSmall
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = item.opponentName,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
                color = FormOpponentText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(R.string.last_five_score_format, item.goalsFor, item.goalsAgainst),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier.width(38.dp)
            )

            Text(
                text = stringResource(
                    if (item.venue == MatchVenue.HOME) R.string.venue_home else R.string.venue_away
                ),
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary,
                textAlign = TextAlign.End,
                modifier = Modifier.width(42.dp)
            )

            Spacer(modifier = Modifier.width(10.dp))

            ResultCircleBadge(
                result = item.result,
                diameter = 20.dp,
                isSummary = false
            )
        }
    }
}

@Composable
private fun ResultCircleBadge(
    result: MatchResult,
    diameter: Dp,
    isSummary: Boolean
) {
    val bgColor = when (result) {
        MatchResult.W -> FormWinGreen
        MatchResult.D -> ProbDrawBar
        MatchResult.L -> ProbHomeBar
    }
    val labelRes = when (result) {
        MatchResult.W -> R.string.result_win
        MatchResult.D -> R.string.result_draw
        MatchResult.L -> R.string.result_loss
    }

    Box(
        modifier = Modifier
            .size(diameter)
            .clip(CircleShape)
            .background(bgColor),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(labelRes),
            style = if (isSummary) {
                MaterialTheme.typography.labelMedium
            } else {
                MaterialTheme.typography.labelSmall
            },
            fontWeight = if (isSummary) FontWeight.ExtraBold else FontWeight.Bold,
            color = TextPrimary
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF050811)
@Composable
private fun MatchDetailScreenPreview() {
    FootballPredictorTheme {
        MatchDetailScreen(
            uiState = MatchDetailUiState(
                match = FakeMatchData.matches.first(),
                selectedTab = DetailTab.PREDICTION
            ),
            onBackClick = {},
            onSelectTab = {},
            onNavigateToMatches = {},
            onNavigateToTable = {}
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF050811)
@Composable
private fun MatchDetailFormTabPreview() {
    FootballPredictorTheme {
        MatchDetailScreen(
            uiState = MatchDetailUiState(
                match = FakeMatchData.matches.first(),
                selectedTab = DetailTab.FORM
            ),
            onBackClick = {},
            onSelectTab = {},
            onNavigateToMatches = {},
            onNavigateToTable = {}
        )
    }
}
