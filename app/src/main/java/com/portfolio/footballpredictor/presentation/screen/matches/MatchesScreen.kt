package com.portfolio.footballpredictor.presentation.screen.matches

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.portfolio.footballpredictor.R
import com.portfolio.footballpredictor.domain.model.DayItem
import com.portfolio.footballpredictor.domain.model.FakeMatchData
import com.portfolio.footballpredictor.domain.model.Match
import com.portfolio.footballpredictor.domain.model.MatchFilter
import com.portfolio.footballpredictor.domain.model.MatchStatus
import com.portfolio.footballpredictor.presentation.components.BottomNavBar
import com.portfolio.footballpredictor.presentation.components.BottomNavTab
import com.portfolio.footballpredictor.presentation.components.GlassCard
import com.portfolio.footballpredictor.presentation.components.TeamBadge
import com.portfolio.footballpredictor.presentation.components.TeamBadgeSize
import com.portfolio.footballpredictor.presentation.theme.AccentBlue
import com.portfolio.footballpredictor.presentation.theme.AccentBlueBorder
import com.portfolio.footballpredictor.presentation.theme.AccentBlueLight
import com.portfolio.footballpredictor.presentation.theme.DayCellInactiveSurface
import com.portfolio.footballpredictor.presentation.theme.FilterChipInactiveSurface
import com.portfolio.footballpredictor.presentation.theme.FootballPredictorTheme
import com.portfolio.footballpredictor.presentation.theme.GlassBorderStrong
import com.portfolio.footballpredictor.presentation.theme.MatchCardBorder
import com.portfolio.footballpredictor.presentation.theme.MatchCardSurface
import com.portfolio.footballpredictor.presentation.theme.MotdGradientEnd
import com.portfolio.footballpredictor.presentation.theme.MotdGradientMid
import com.portfolio.footballpredictor.presentation.theme.MotdGradientStart
import com.portfolio.footballpredictor.presentation.theme.MotdPillBorder
import com.portfolio.footballpredictor.presentation.theme.MotdPillFill
import com.portfolio.footballpredictor.presentation.theme.NavyGradientBackground
import com.portfolio.footballpredictor.presentation.theme.NotificationButtonSurface
import com.portfolio.footballpredictor.presentation.theme.PillFinishedSurface
import com.portfolio.footballpredictor.presentation.theme.PillNeutralSlate
import com.portfolio.footballpredictor.presentation.theme.PillRedPrimary
import com.portfolio.footballpredictor.presentation.theme.PillRedSecondary
import com.portfolio.footballpredictor.presentation.theme.TextChipInactive
import com.portfolio.footballpredictor.presentation.theme.TextMuted
import com.portfolio.footballpredictor.presentation.theme.TextPrimary
import com.portfolio.footballpredictor.presentation.theme.TextSubtitleLight
import com.portfolio.footballpredictor.presentation.theme.UnreadDotRed
import com.portfolio.footballpredictor.presentation.theme.UnreadDotRing

/**
 * Layar utama Matches dengan ViewModel terhubung ke UI statis lokal.
 */
@Composable
fun MatchesRoute(
    onMatchClick: (Int) -> Unit,
    onNavigateToTable: () -> Unit,
    viewModel: MatchesViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    MatchesScreen(
        uiState = uiState,
        onSelectDay = viewModel::onSelectDay,
        onSelectFilter = viewModel::onSelectFilter,
        onMatchClick = onMatchClick,
        onNavigateToTable = onNavigateToTable
    )
}

/**
 * Tampilan utama layar Matches sesuai desain Figma.
 */
@Composable
fun MatchesScreen(
    uiState: MatchesUiState,
    onSelectDay: (String) -> Unit,
    onSelectFilter: (MatchFilter) -> Unit,
    onMatchClick: (Int) -> Unit,
    onNavigateToTable: () -> Unit,
    modifier: Modifier = Modifier
) {
    NavyGradientBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            MatchesHeader()

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 24.dp,
                    end = 24.dp,
                    top = 4.dp,
                    bottom = 112.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item(key = "day_strip") {
                    DayStripRow(
                        days = uiState.days,
                        selectedDateIso = uiState.selectedDateIso,
                        onSelectDay = onSelectDay
                    )
                }

                uiState.featuredMatch?.let { featured ->
                    item(key = "match_of_the_day") {
                        Spacer(modifier = Modifier.height(4.dp))
                        MatchOfTheDayCard(
                            match = featured,
                            onClick = { onMatchClick(featured.id) }
                        )
                    }
                }

                item(key = "section_header_and_filters") {
                    Spacer(modifier = Modifier.height(4.dp))
                    SectionTitleAndFilters(
                        selectedDay = uiState.days.firstOrNull { it.isoDate == uiState.selectedDateIso },
                        selectedFilter = uiState.selectedFilter,
                        onSelectFilter = onSelectFilter
                    )
                }

                if (uiState.filteredMatches.isEmpty()) {
                    item(key = "empty_matches") {
                        EmptyMatchesCard(
                            hasMatchesOnDay = uiState.featuredMatch != null ||
                                uiState.selectedDateIso == FakeMatchData.DEFAULT_SELECTED_DATE_ISO
                        )
                    }
                } else {
                    items(
                        items = uiState.filteredMatches,
                        key = { match -> match.id }
                    ) { match ->
                        MatchListItemCard(
                            match = match,
                            onClick = { onMatchClick(match.id) }
                        )
                    }
                }
            }
        }

        BottomNavBar(
            selectedTab = BottomNavTab.MATCHES,
            onSelectTab = { tab ->
                if (tab == BottomNavTab.TABLE) {
                    onNavigateToTable()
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
private fun MatchesHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, top = 16.dp, bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary
        )

        // Ikon notifikasi bersifat dekoratif non-aktif pada tahap ini.
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(NotificationButtonSurface)
                .border(width = 1.dp, color = GlassBorderStrong, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = stringResource(R.string.cd_notifications),
                tint = TextPrimary,
                modifier = Modifier.size(20.dp)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (-10).dp, y = 10.dp)
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(UnreadDotRing)
                    .padding(1.dp)
                    .clip(CircleShape)
                    .background(UnreadDotRed)
            )
        }
    }
}

@Composable
private fun DayStripRow(
    days: List<DayItem>,
    selectedDateIso: String,
    onSelectDay: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        days.forEach { day ->
            val isSelected = day.isoDate == selectedDateIso
            DayCell(
                day = day,
                selected = isSelected,
                onClick = { onSelectDay(day.isoDate) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun DayCell(
    day: DayItem,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(12.dp)
    val containerColor = if (selected) AccentBlue else DayCellInactiveSurface
    val borderColor = if (selected) AccentBlueBorder else MatchCardBorder
    val dayTextColor = if (selected) AccentBlueLight else TextMuted

    Column(
        modifier = modifier
            .height(if (selected) 63.dp else 57.dp)
            .clip(shape)
            .background(containerColor)
            .border(width = 1.dp, color = borderColor, shape = shape)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = day.dayLabel,
            style = MaterialTheme.typography.labelMedium,
            color = dayTextColor
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = day.dateNumber,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        if (selected) {
            Spacer(modifier = Modifier.height(3.dp))
            Box(
                modifier = Modifier
                    .size(4.dp)
                    .clip(CircleShape)
                    .background(TextPrimary)
            )
        }
    }
}

@Composable
private fun MatchOfTheDayCard(
    match: Match,
    onClick: () -> Unit
) {
    val motdBrush = Brush.linearGradient(
        colors = listOf(MotdGradientStart, MotdGradientMid, MotdGradientEnd),
        start = Offset(0f, 0f),
        end = Offset(900f, 500f)
    )

    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        backgroundBrush = motdBrush,
        borderColor = GlassBorderStrong,
        cornerRadius = 16.dp,
        contentPadding = PaddingValues(21.dp),
        onClick = onClick
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = stringResource(R.string.match_of_the_day),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Medium,
                color = TextSubtitleLight
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TeamBadge(
                    shortName = match.home.shortName,
                    size = TeamBadgeSize.Medium
                )
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = match.kickoffTimeLabel,
                        style = MaterialTheme.typography.displaySmall,
                        color = TextPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MotdPillFill)
                            .border(width = 1.dp, color = MotdPillBorder, shape = CircleShape)
                            .padding(horizontal = 15.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = stringResource(
                                R.string.predicted_badge_format,
                                match.favoriteTeamShortName,
                                match.favoriteWinPct
                            ),
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimary
                        )
                    }
                }
                TeamBadge(
                    shortName = match.away.shortName,
                    size = TeamBadgeSize.Medium
                )
            }
        }
    }
}

@Composable
private fun SectionTitleAndFilters(
    selectedDay: DayItem?,
    selectedFilter: MatchFilter,
    onSelectFilter: (MatchFilter) -> Unit
) {
    val headingText = if (selectedDay?.isoDate == FakeMatchData.DEFAULT_SELECTED_DATE_ISO) {
        stringResource(R.string.saturday_date_heading)
    } else {
        "${selectedDay?.dayLabel.orEmpty()} ${selectedDay?.dateNumber.orEmpty()} November".trim()
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = headingText,
            style = MaterialTheme.typography.titleLarge,
            color = TextPrimary
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilterChipButton(
                label = stringResource(R.string.filter_all),
                selected = selectedFilter == MatchFilter.ALL,
                onClick = { onSelectFilter(MatchFilter.ALL) }
            )
            FilterChipButton(
                label = stringResource(R.string.filter_upcoming),
                selected = selectedFilter == MatchFilter.UPCOMING,
                onClick = { onSelectFilter(MatchFilter.UPCOMING) }
            )
            FilterChipButton(
                label = stringResource(R.string.filter_finished),
                selected = selectedFilter == MatchFilter.FINISHED,
                onClick = { onSelectFilter(MatchFilter.FINISHED) }
            )
        }
    }
}

@Composable
private fun FilterChipButton(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val containerColor = if (selected) AccentBlue else FilterChipInactiveSurface
    val textColor = if (selected) TextPrimary else TextChipInactive

    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(containerColor)
            .then(
                if (selected) {
                    Modifier
                } else {
                    Modifier.border(width = 1.dp, color = MatchCardBorder, shape = CircleShape)
                }
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 7.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = textColor
        )
    }
}

@Composable
private fun MatchListItemCard(
    match: Match,
    onClick: () -> Unit
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = MatchCardSurface,
        borderColor = MatchCardBorder,
        cornerRadius = 16.dp,
        contentPadding = PaddingValues(17.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TeamBadge(
                shortName = match.home.shortName,
                size = TeamBadgeSize.Small
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = match.kickoffTimeLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = TextMuted
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = stringResource(
                        R.string.match_vs_title_format,
                        match.home.name,
                        match.away.name
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextPrimary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                MatchStatusPill(match = match)
            }
            TeamBadge(
                shortName = match.away.shortName,
                size = TeamBadgeSize.Small
            )
        }
    }
}

@Composable
private fun MatchStatusPill(match: Match) {
    val (pillColor, pillTextColor, pillText) = when {
        match.status == MatchStatus.FINISHED && match.score != null -> {
            Triple(
                PillFinishedSurface,
                TextChipInactive,
                stringResource(R.string.match_ft_score_format, match.score.home, match.score.away)
            )
        }
        else -> {
            val favorite = match.favoriteTeamShortName
            val bgColor = when (favorite) {
                "ARS" -> PillRedPrimary
                "LIV" -> PillRedSecondary
                else -> PillNeutralSlate
            }
            val txtColor = if (bgColor == PillNeutralSlate) TextSubtitleLight else TextPrimary
            Triple(
                bgColor,
                txtColor,
                stringResource(R.string.match_badge_pct_format, favorite, match.favoriteWinPct)
            )
        }
    }

    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(pillColor)
            .padding(horizontal = 12.dp, vertical = 3.dp)
    ) {
        Text(
            text = pillText,
            style = MaterialTheme.typography.labelSmall,
            color = pillTextColor
        )
    }
}

@Composable
private fun EmptyMatchesCard(hasMatchesOnDay: Boolean) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = MatchCardSurface,
        borderColor = MatchCardBorder
    ) {
        Text(
            text = stringResource(
                if (hasMatchesOnDay) R.string.no_matches_for_filter else R.string.no_matches_for_day
            ),
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF050811)
@Composable
private fun MatchesScreenPreview() {
    FootballPredictorTheme {
        MatchesScreen(
            uiState = MatchesUiState(
                selectedDateIso = FakeMatchData.DEFAULT_SELECTED_DATE_ISO,
                days = FakeMatchData.weekDays,
                selectedFilter = MatchFilter.ALL,
                featuredMatch = FakeMatchData.matches.first(),
                filteredMatches = FakeMatchData.matches
            ),
            onSelectDay = {},
            onSelectFilter = {},
            onMatchClick = {},
            onNavigateToTable = {}
        )
    }
}
